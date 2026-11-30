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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bdb implements CameraView.CameraViewDelegate, it7, ed, n6d, ahc, xbb, pab {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ bdb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        lr5 I0 = gl.I0(i5dVar, false);
        int i = I0.a;
        jeb jebVar = this.b;
        jebVar.Z = i;
        jebVar.a0 = I0.b;
        jebVar.b0 = I0.c;
        jebVar.c0 = I0.d;
        jebVar.n.requestLayout();
        return i5d.b;
    }

    @Override // ahc
    public final void a(og4 og4Var) {
        rab rabVar;
        tp6 tp6Var;
        if (og4Var == null || (rabVar = this.b.L1) == null || (tp6Var = rabVar.a1) == null) {
            return;
        }
        og4Var.c(new wj6(tp6Var, (byte) 29));
    }

    @Override // n6d
    public final void b(float f) {
        jeb jebVar = this.b;
        odb odbVar = jebVar.C0;
        if (odbVar != null) {
            jebVar.U1 = f;
            odbVar.setZoom(f);
        }
        jebVar.j0(true);
    }

    @Override // xbb
    public final void c(final mcb mcbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, pbb pbbVar, final ibb ibbVar) {
        int i2 = 0;
        switch (this.a) {
            case 9:
                ArrayList arrayList = mcbVar.b;
                jeb jebVar = this.b;
                if (jebVar.L1 != null) {
                    jebVar.Y0.x(5, true);
                    jebVar.L1.E0 = mcbVar;
                    int i3 = jebVar.c;
                    int i4 = qcb.a;
                    SerializedData serializedData = new SerializedData(true);
                    qcb.c(serializedData, mcbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    qcb.c(serializedData2, mcbVar);
                    ce7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    rab rabVar = jebVar.L1;
                    rabVar.G0 = z3;
                    rabVar.H0 = z2;
                    rabVar.F0.clear();
                    jebVar.L1.F0.addAll(arrayList);
                    rab rabVar2 = jebVar.L1;
                    rabVar2.l = true;
                    rabVar2.v0 = inputPeer;
                    ArrayList arrayList2 = jebVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            rab rabVar3 = (rab) obj;
                            rabVar3.E0 = mcbVar;
                            ArrayList arrayList3 = rabVar3.F0;
                            rabVar3.G0 = z3;
                            rabVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            rabVar3.l = true;
                            rabVar3.v0 = inputPeer;
                        }
                    }
                    jebVar.g(new pbb((Object) jebVar, (Object) pbbVar, (byte) 4));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final jeb jebVar2 = this.b;
                kye.b(strArr, strArr, new gfc() { // from class: zcb
                    @Override // gfc
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final jeb jebVar3 = jeb.this;
                        int i5 = jebVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ibb ibbVar2 = ibbVar;
                        if (!booleanValue) {
                            ibbVar2.run();
                            return;
                        }
                        odb odbVar = jebVar3.C0;
                        if (odbVar == null || odbVar.isFrontface()) {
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
                        final long e = (inputPeer2 == null || (inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) ? pdc.h(i5).e() : fg3.m(inputPeer2);
                        tL_startLive.privacy_rules.addAll(mcbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() { // from class: adb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                gl.d3(new yya(jeb.this, tLObject, tL_startLive, z7, e, z6, tL_error, ibbVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // pab
    public final Bitmap g(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        jeb jebVar = this.b;
        String B = jebVar.B();
        if (TextUtils.equals(B, jebVar.E())) {
            B = null;
        }
        jebVar.e0(jebVar.g0 == 0 ? B : null);
        o6d o6dVar = jebVar.W0;
        if (o6dVar != null) {
            jebVar.U1 = 0.0f;
            o6dVar.b(false, 0.0f);
        }
        jebVar.m0(true);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        rab rabVar = null;
        jeb jebVar = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    jebVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    jebVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 4:
            case 6:
            default:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    jebVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            case 5:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    jebVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    yc4.g(e4, true);
                    return;
                }
            case 7:
                int i2 = jebVar.c;
                rab rabVar2 = jebVar.L1;
                if (rabVar2 != null) {
                    rabVar2.D0 = ce7.s1(i2).l5();
                    jebVar.W1 = !jebVar.L1.c;
                    jebVar.g(null);
                    jebVar.j();
                    jebVar.k();
                    jebVar.x();
                    rab rabVar3 = jebVar.L1;
                    rabVar3.i(true);
                    rabVar3.C0 = jebVar.d1.getText();
                    jebVar.L1 = null;
                    jebVar.W(rabVar3, true);
                    kr3 kr3Var = ce7.s1(i2).O1().w;
                    if (rabVar3.c) {
                        kr3Var.d(rabVar3);
                    } else {
                        ArrayList arrayList = kr3Var.b;
                        if (!rabVar3.u) {
                            kr3Var.e(rabVar3);
                            rabVar3.b = Utilities.b.nextLong();
                            jr3 jr3Var = new jr3(rabVar3);
                            arrayList.remove(rabVar3);
                            arrayList.add(0, rabVar3);
                            kr3Var.a(jr3Var);
                        }
                    }
                    jebVar.J(0, true);
                    break;
                }
                break;
            case 8:
                rab rabVar4 = jebVar.L1;
                if (rabVar4 == null || rabVar4.g || ((rabVar4.n && !rabVar4.u) || !rabVar4.c)) {
                    rabVar = rabVar4;
                } else {
                    ce7.s1(jebVar.c).O1().w.b(jebVar.L1);
                    jebVar.L1 = null;
                }
                if (rabVar != null && (rabVar.o || rabVar.g || (rabVar.n && !rabVar.u))) {
                    jebVar.p(true);
                    break;
                } else {
                    jebVar.J(0, true);
                    break;
                }
                break;
        }
    }
}
