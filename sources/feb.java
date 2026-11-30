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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class feb implements CameraView.CameraViewDelegate, fd, iic, xbb, qu7, f8d, ddb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    public /* synthetic */ feb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        int i = I0.a;
        qfb qfbVar = this.b;
        qfbVar.Z = i;
        qfbVar.a0 = I0.b;
        qfbVar.b0 = I0.c;
        qfbVar.c0 = I0.d;
        qfbVar.n.requestLayout();
        return a7d.b;
    }

    @Override // iic
    public final void a(ug4 ug4Var) {
        zbb zbbVar;
        wq6 wq6Var;
        if (ug4Var == null || (zbbVar = this.b.L1) == null || (wq6Var = zbbVar.a1) == null) {
            return;
        }
        ug4Var.c(new al6(wq6Var, (byte) 29));
    }

    @Override // f8d
    public final void b(float f) {
        qfb qfbVar = this.b;
        veb vebVar = qfbVar.C0;
        if (vebVar != null) {
            qfbVar.U1 = f;
            vebVar.setZoom(f);
        }
        qfbVar.j0(true);
    }

    @Override // ddb
    public final void c(final sdb sdbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, pcb pcbVar, final qbb qbbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = sdbVar.b;
                qfb qfbVar = this.b;
                if (qfbVar.L1 != null) {
                    byte b = 5;
                    qfbVar.Y0.x(5, true);
                    qfbVar.L1.E0 = sdbVar;
                    int i3 = qfbVar.c;
                    int i4 = wdb.a;
                    SerializedData serializedData = new SerializedData(true);
                    wdb.c(serializedData, sdbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    wdb.c(serializedData2, sdbVar);
                    ef7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    zbb zbbVar = qfbVar.L1;
                    zbbVar.G0 = z3;
                    zbbVar.H0 = z2;
                    zbbVar.F0.clear();
                    qfbVar.L1.F0.addAll(arrayList);
                    zbb zbbVar2 = qfbVar.L1;
                    zbbVar2.l = true;
                    zbbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = qfbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zbb zbbVar3 = (zbb) obj;
                            zbbVar3.E0 = sdbVar;
                            ArrayList arrayList3 = zbbVar3.F0;
                            zbbVar3.G0 = z3;
                            zbbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            zbbVar3.l = true;
                            zbbVar3.v0 = inputPeer;
                        }
                    }
                    qfbVar.g(new pcb(qfbVar, pcbVar, b));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final qfb qfbVar2 = this.b;
                e0f.b(strArr, strArr, new ngc() { // from class: eeb
                    @Override // ngc
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final qfb qfbVar3 = qfb.this;
                        int i5 = qfbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final qbb qbbVar2 = qbbVar;
                        if (!booleanValue) {
                            qbbVar2.run();
                            return;
                        }
                        veb vebVar = qfbVar3.C0;
                        if (vebVar == null || vebVar.isFrontface()) {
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
                        final long e = (inputPeer2 == null || (inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) ? wec.h(i5).e() : ig3.m(inputPeer2);
                        tL_startLive.privacy_rules.addAll(sdbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() { // from class: ieb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                hl.d3(new f0b(qfb.this, tLObject, tL_startLive, z7, e, z6, tL_error, qbbVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // xbb
    public final Bitmap h(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        qfb qfbVar = this.b;
        String B = qfbVar.B();
        if (TextUtils.equals(B, qfbVar.E())) {
            B = null;
        }
        qfbVar.e0(qfbVar.g0 == 0 ? B : null);
        g8d g8dVar = qfbVar.W0;
        if (g8dVar != null) {
            qfbVar.U1 = 0.0f;
            g8dVar.b(false, 0.0f);
        }
        qfbVar.m0(true);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        zbb zbbVar = null;
        qfb qfbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qfbVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                zbb zbbVar2 = qfbVar.L1;
                if (zbbVar2 == null || zbbVar2.g || ((zbbVar2.n && !zbbVar2.u) || !zbbVar2.c)) {
                    zbbVar = zbbVar2;
                } else {
                    ef7.s1(qfbVar.c).O1().w.b(qfbVar.L1);
                    qfbVar.L1 = null;
                }
                if (zbbVar != null && (zbbVar.o || zbbVar.g || (zbbVar.n && !zbbVar.u))) {
                    qfbVar.p(true);
                    break;
                } else {
                    qfbVar.J(0, true);
                    break;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qfbVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qfbVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qfbVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = qfbVar.c;
                zbb zbbVar3 = qfbVar.L1;
                if (zbbVar3 != null) {
                    zbbVar3.D0 = ef7.s1(i2).l5();
                    qfbVar.W1 = !qfbVar.L1.c;
                    qfbVar.g(null);
                    qfbVar.j();
                    qfbVar.k();
                    qfbVar.x();
                    zbb zbbVar4 = qfbVar.L1;
                    zbbVar4.i(true);
                    zbbVar4.C0 = qfbVar.d1.getText();
                    qfbVar.L1 = null;
                    qfbVar.W(zbbVar4, true);
                    nr3 nr3Var = ef7.s1(i2).O1().w;
                    if (zbbVar4.c) {
                        nr3Var.d(zbbVar4);
                    } else {
                        ArrayList arrayList = nr3Var.b;
                        if (!zbbVar4.u) {
                            nr3Var.e(zbbVar4);
                            zbbVar4.b = Utilities.b.nextLong();
                            mr3 mr3Var = new mr3(zbbVar4);
                            arrayList.remove(zbbVar4);
                            arrayList.add(0, zbbVar4);
                            nr3Var.a(mr3Var);
                        }
                    }
                    qfbVar.J(0, true);
                    break;
                }
                break;
        }
    }
}
