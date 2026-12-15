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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jkb implements CameraView.CameraViewDelegate, vd, soc, bib, vz7, ped, gjb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ jkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // soc
    public final void a(rj4 rj4Var) {
        dib dibVar;
        vu6 vu6Var;
        if (rj4Var == null || (dibVar = this.b.L1) == null || (vu6Var = dibVar.a1) == null) {
            return;
        }
        rj4Var.c(new pv2(vu6Var));
    }

    @Override // ped
    public final void b(float f) {
        ulb ulbVar = this.b;
        zkb zkbVar = ulbVar.C0;
        if (zkbVar != null) {
            ulbVar.U1 = f;
            zkbVar.setZoom(f);
        }
        ulbVar.j0(true);
    }

    @Override // gjb
    public final void c(final wjb wjbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, seb sebVar, final x8b x8bVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = wjbVar.b;
                ulb ulbVar = this.b;
                if (ulbVar.L1 != null) {
                    ulbVar.Y0.x(5, true);
                    ulbVar.L1.E0 = wjbVar;
                    int i3 = ulbVar.c;
                    int i4 = akb.a;
                    SerializedData serializedData = new SerializedData(true);
                    akb.c(serializedData, wjbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    akb.c(serializedData2, wjbVar);
                    lj7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    dib dibVar = ulbVar.L1;
                    dibVar.G0 = z3;
                    dibVar.H0 = z2;
                    dibVar.F0.clear();
                    ulbVar.L1.F0.addAll(arrayList);
                    dib dibVar2 = ulbVar.L1;
                    dibVar2.l = true;
                    dibVar2.v0 = inputPeer;
                    ArrayList arrayList2 = ulbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            dib dibVar3 = (dib) obj;
                            dibVar3.E0 = wjbVar;
                            ArrayList arrayList3 = dibVar3.F0;
                            dibVar3.G0 = z3;
                            dibVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            dibVar3.l = true;
                            dibVar3.v0 = inputPeer;
                        }
                    }
                    ulbVar.g(new seb((Object) ulbVar, (Object) sebVar, (byte) 27));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final ulb ulbVar2 = this.b;
                x6f.b(strArr, strArr, new xmc() { // from class: ikb
                    @Override // xmc
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final ulb ulbVar3 = ulb.this;
                        int i5 = ulbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final x8b x8bVar2 = x8bVar;
                        if (!booleanValue) {
                            x8bVar2.run();
                            return;
                        }
                        zkb zkbVar = ulbVar3.C0;
                        if (zkbVar == null || zkbVar.isFrontface()) {
                            z5 = true;
                            z6 = true;
                        } else {
                            z6 = false;
                            z5 = true;
                        }
                        final TL_stories.TL_startLive tL_startLive = new TL_stories.TL_startLive();
                        tL_startLive.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer2 = inputPeer;
                        tL_startLive.peer = inputPeer2 == null ? new TLRPC.TL_inputPeerSelf() : inputPeer2;
                        final long e = (inputPeer2 == null || (inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) ? dlc.h(i5).e() : si3.m(inputPeer2);
                        tL_startLive.privacy_rules.addAll(wjbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() { // from class: mkb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                bm.f3(new f6b(ulb.this, tLObject, tL_startLive, z7, e, z6, tL_error, x8bVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // bib
    public final Bitmap g(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        dib dibVar = null;
        ulb ulbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ulbVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                dib dibVar2 = ulbVar.L1;
                if (dibVar2 == null || dibVar2.g || ((dibVar2.n && !dibVar2.u) || !dibVar2.c)) {
                    dibVar = dibVar2;
                } else {
                    lj7.s1(ulbVar.c).O1().w.b(ulbVar.L1);
                    ulbVar.L1 = null;
                }
                if (dibVar != null && (dibVar.o || dibVar.g || (dibVar.n && !dibVar.u))) {
                    ulbVar.p(true);
                    break;
                } else {
                    ulbVar.J(0, true);
                    break;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ulbVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ulbVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ulbVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    bg4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = ulbVar.c;
                dib dibVar3 = ulbVar.L1;
                if (dibVar3 != null) {
                    dibVar3.D0 = lj7.s1(i2).m5();
                    ulbVar.W1 = !ulbVar.L1.c;
                    ulbVar.g(null);
                    ulbVar.j();
                    ulbVar.k();
                    ulbVar.x();
                    dib dibVar4 = ulbVar.L1;
                    dibVar4.i(true);
                    dibVar4.C0 = ulbVar.d1.getText();
                    ulbVar.L1 = null;
                    ulbVar.W(dibVar4, true);
                    zt3 zt3Var = lj7.s1(i2).O1().w;
                    if (dibVar4.c) {
                        zt3Var.d(dibVar4);
                    } else {
                        ArrayList arrayList = zt3Var.b;
                        if (!dibVar4.u) {
                            zt3Var.e(dibVar4);
                            dibVar4.b = Utilities.b.nextLong();
                            yt3 yt3Var = new yt3(dibVar4);
                            arrayList.remove(dibVar4);
                            arrayList.add(0, dibVar4);
                            zt3Var.a(yt3Var);
                        }
                    }
                    ulbVar.J(0, true);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        ulb ulbVar = this.b;
        String B = ulbVar.B();
        if (TextUtils.equals(B, ulbVar.E())) {
            B = null;
        }
        ulbVar.e0(ulbVar.g0 == 0 ? B : null);
        qed qedVar = ulbVar.W0;
        if (qedVar != null) {
            ulbVar.U1 = 0.0f;
            qedVar.b(false, 0.0f);
        }
        ulbVar.m0(true);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        int i = I0.a;
        ulb ulbVar = this.b;
        ulbVar.Z = i;
        ulbVar.a0 = I0.b;
        ulbVar.b0 = I0.c;
        ulbVar.c0 = I0.d;
        ulbVar.n.requestLayout();
        return ndd.b;
    }
}
