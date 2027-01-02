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
import org.telegram.tgnet.SerializedSizeCalculator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t7b implements CameraView.CameraViewDelegate, te, wlf, q5b, vu7, pcg, s6b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ t7b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // wlf
    public final void a(jg4 jg4Var) {
        s5b s5bVar;
        xp6 xp6Var;
        if (jg4Var == null || (s5bVar = this.b.O1) == null || (xp6Var = s5bVar.a1) == null) {
            return;
        }
        jg4Var.c(new kg4(xp6Var));
    }

    @Override // pcg
    public final void b(float f) {
        e9b e9bVar = this.b;
        k8b k8bVar = e9bVar.F0;
        if (k8bVar != null) {
            e9bVar.X1 = f;
            k8bVar.setZoom(f);
        }
        e9bVar.j0(true);
    }

    @Override // s6b
    public final void c(final h7b h7bVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final r2c r2cVar, final int i, l3b l3bVar, final kqa kqaVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = h7bVar.b;
                e9b e9bVar = this.b;
                if (e9bVar.O1 != null) {
                    e9bVar.b1.x(5, true);
                    e9bVar.O1.E0 = h7bVar;
                    int i3 = e9bVar.c;
                    int i4 = la1.b;
                    SerializedSizeCalculator serializedSizeCalculator = new SerializedSizeCalculator();
                    la1.c(serializedSizeCalculator, h7bVar);
                    SerializedData serializedData = new SerializedData(serializedSizeCalculator.length());
                    la1.c(serializedData, h7bVar);
                    rd7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData.toByteArray())).apply();
                    serializedData.cleanup();
                    s5b s5bVar = e9bVar.O1;
                    s5bVar.G0 = z3;
                    s5bVar.H0 = z2;
                    s5bVar.F0.clear();
                    e9bVar.O1.F0.addAll(arrayList);
                    s5b s5bVar2 = e9bVar.O1;
                    s5bVar2.l = true;
                    s5bVar2.v0 = r2cVar;
                    ArrayList arrayList2 = e9bVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            s5b s5bVar3 = (s5b) obj;
                            s5bVar3.E0 = h7bVar;
                            ArrayList arrayList3 = s5bVar3.F0;
                            s5bVar3.G0 = z3;
                            s5bVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            s5bVar3.l = true;
                            s5bVar3.v0 = r2cVar;
                        }
                    }
                    e9bVar.g(new l3b(e9bVar, l3bVar, (byte) 23));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final e9b e9bVar2 = this.b;
                s6i.b(strArr, strArr, new xjf() { // from class: s7b
                    @Override // xjf
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final e9b e9bVar3 = e9b.this;
                        int i5 = e9bVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final kqa kqaVar2 = kqaVar;
                        if (!booleanValue) {
                            kqaVar2.run();
                            return;
                        }
                        k8b k8bVar = e9bVar3.F0;
                        if (k8bVar == null || k8bVar.isFrontface()) {
                            z5 = true;
                            z6 = true;
                        } else {
                            z6 = false;
                            z5 = true;
                        }
                        final ene eneVar = new ene();
                        eneVar.privacy_rules = new ArrayList<>();
                        eneVar.noforwards = z2 ^ z5;
                        r2c r2cVar2 = r2cVar;
                        eneVar.peer = r2cVar2 == null ? new a3c() : r2cVar2;
                        final long e = (r2cVar2 == null || (r2cVar2 instanceof a3c)) ? yhf.h(i5).e() : pth.m(r2cVar2);
                        eneVar.privacy_rules.addAll(h7bVar.b);
                        eneVar.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        eneVar.rtmp_stream = z7;
                        eneVar.messages_enabled = Boolean.valueOf(z);
                        eneVar.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(eneVar, new RequestDelegate() { // from class: w7b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                pm.h3(new oua(e9b.this, tLObject, eneVar, z7, e, z6, bvbVar, kqaVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // q5b
    public final Bitmap i(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        e9b e9bVar = this.b;
        String B = e9bVar.B();
        if (TextUtils.equals(B, e9bVar.E())) {
            B = null;
        }
        e9bVar.e0(e9bVar.j0 == 0 ? B : null);
        qcg qcgVar = e9bVar.Z0;
        if (qcgVar != null) {
            e9bVar.X1 = 0.0f;
            qcgVar.b(false, 0.0f);
        }
        e9bVar.m0(true);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        s5b s5bVar = null;
        e9b e9bVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    e9bVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                s5b s5bVar2 = e9bVar.O1;
                if (s5bVar2 == null || s5bVar2.g || ((s5bVar2.n && !s5bVar2.u) || !s5bVar2.c)) {
                    s5bVar = s5bVar2;
                } else {
                    rd7.w1(e9bVar.c).S1().w.b(e9bVar.O1);
                    e9bVar.O1 = null;
                }
                if (s5bVar != null && (s5bVar.o || s5bVar.g || (s5bVar.n && !s5bVar.u))) {
                    e9bVar.p(true);
                    break;
                } else {
                    e9bVar.J(0, true);
                    break;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    e9bVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    e9bVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    e9bVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = e9bVar.c;
                s5b s5bVar3 = e9bVar.O1;
                if (s5bVar3 != null) {
                    s5bVar3.D0 = rd7.w1(i2).q5();
                    e9bVar.Z1 = !e9bVar.O1.c;
                    e9bVar.g(null);
                    e9bVar.j();
                    e9bVar.k();
                    e9bVar.x();
                    s5b s5bVar4 = e9bVar.O1;
                    s5bVar4.i(true);
                    s5bVar4.C0 = e9bVar.g1.getText();
                    e9bVar.O1 = null;
                    e9bVar.W(s5bVar4, true);
                    rr3 rr3Var = rd7.w1(i2).S1().w;
                    if (s5bVar4.c) {
                        rr3Var.d(s5bVar4);
                    } else {
                        ArrayList arrayList = rr3Var.b;
                        if (!s5bVar4.u) {
                            rr3Var.e(s5bVar4);
                            s5bVar4.b = Utilities.b.nextLong();
                            qr3 qr3Var = new qr3(s5bVar4);
                            arrayList.remove(s5bVar4);
                            arrayList.add(0, s5bVar4);
                            rr3Var.a(qr3Var);
                        }
                    }
                    e9bVar.J(0, true);
                    break;
                }
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        int i = J0.a;
        e9b e9bVar = this.b;
        e9bVar.c0 = i;
        e9bVar.d0 = J0.b;
        e9bVar.e0 = J0.c;
        e9bVar.f0 = J0.d;
        e9bVar.n.requestLayout();
        return mbg.b;
    }
}
