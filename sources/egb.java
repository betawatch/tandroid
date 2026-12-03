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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class egb implements CameraView.CameraViewDelegate, md, kkc, udb, lw7, iad, afb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ egb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // kkc
    public final void a(mi4 mi4Var) {
        wdb wdbVar;
        ns6 ns6Var;
        if (mi4Var == null || (wdbVar = this.b.L1) == null || (ns6Var = wdbVar.a1) == null) {
            return;
        }
        mi4Var.c(new nz3((Object) ns6Var, (byte) 2));
    }

    @Override // iad
    public final void b(float f) {
        ohb ohbVar = this.b;
        tgb tgbVar = ohbVar.C0;
        if (tgbVar != null) {
            ohbVar.U1 = f;
            tgbVar.setZoom(f);
        }
        ohbVar.j0(true);
    }

    @Override // afb
    public final void c(final qfb qfbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, ieb iebVar, final ocb ocbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = qfbVar.b;
                ohb ohbVar = this.b;
                if (ohbVar.L1 != null) {
                    ohbVar.Y0.x(5, true);
                    ohbVar.L1.E0 = qfbVar;
                    int i3 = ohbVar.c;
                    int i4 = ufb.a;
                    SerializedData serializedData = new SerializedData(true);
                    ufb.c(serializedData, qfbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    ufb.c(serializedData2, qfbVar);
                    zg7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    wdb wdbVar = ohbVar.L1;
                    wdbVar.G0 = z3;
                    wdbVar.H0 = z2;
                    wdbVar.F0.clear();
                    ohbVar.L1.F0.addAll(arrayList);
                    wdb wdbVar2 = ohbVar.L1;
                    wdbVar2.l = true;
                    wdbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = ohbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            wdb wdbVar3 = (wdb) obj;
                            wdbVar3.E0 = qfbVar;
                            ArrayList arrayList3 = wdbVar3.F0;
                            wdbVar3.G0 = z3;
                            wdbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            wdbVar3.l = true;
                            wdbVar3.v0 = inputPeer;
                        }
                    }
                    ohbVar.g(new ieb((Object) ohbVar, (Object) iebVar, (byte) 6));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final ohb ohbVar2 = this.b;
                i2f.b(strArr, strArr, new qic() { // from class: dgb
                    @Override // qic
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final ohb ohbVar3 = ohb.this;
                        int i5 = ohbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ocb ocbVar2 = ocbVar;
                        if (!booleanValue) {
                            ocbVar2.run();
                            return;
                        }
                        tgb tgbVar = ohbVar3.C0;
                        if (tgbVar == null || tgbVar.isFrontface()) {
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
                        final long e = (inputPeer2 == null || (inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) ? ygc.h(i5).e() : uh3.m(inputPeer2);
                        tL_startLive.privacy_rules.addAll(qfbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() { // from class: ggb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                ol.d3(new d2b(ohb.this, tLObject, tL_startLive, z7, e, z6, tL_error, ocbVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // udb
    public final Bitmap h(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        wdb wdbVar = null;
        ohb ohbVar = this.b;
        switch (b) {
            case 1:
                ohbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ohbVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                wdb wdbVar2 = ohbVar.L1;
                if (wdbVar2 == null || wdbVar2.g || ((wdbVar2.n && !wdbVar2.u) || !wdbVar2.c)) {
                    wdbVar = wdbVar2;
                } else {
                    zg7.s1(ohbVar.c).O1().w.b(ohbVar.L1);
                    ohbVar.L1 = null;
                }
                if (wdbVar != null && (wdbVar.o || wdbVar.g || (wdbVar.n && !wdbVar.u))) {
                    ohbVar.p(true);
                    break;
                } else {
                    ohbVar.J(0, true);
                    break;
                }
            case 3:
                ohbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ohbVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ohbVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            case 6:
                ohbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ohbVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = ohbVar.c;
                wdb wdbVar3 = ohbVar.L1;
                if (wdbVar3 != null) {
                    wdbVar3.D0 = zg7.s1(i2).k5();
                    ohbVar.W1 = !ohbVar.L1.c;
                    ohbVar.g(null);
                    ohbVar.j();
                    ohbVar.k();
                    ohbVar.x();
                    wdb wdbVar4 = ohbVar.L1;
                    wdbVar4.i(true);
                    wdbVar4.C0 = ohbVar.d1.getText();
                    ohbVar.L1 = null;
                    ohbVar.W(wdbVar4, true);
                    bt3 bt3Var = zg7.s1(i2).O1().w;
                    if (wdbVar4.c) {
                        bt3Var.d(wdbVar4);
                    } else {
                        ArrayList arrayList = bt3Var.b;
                        if (!wdbVar4.u) {
                            bt3Var.e(wdbVar4);
                            wdbVar4.b = Utilities.b.nextLong();
                            at3 at3Var = new at3(wdbVar4);
                            arrayList.remove(wdbVar4);
                            arrayList.add(0, wdbVar4);
                            bt3Var.a(at3Var);
                        }
                    }
                    ohbVar.J(0, true);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        ohb ohbVar = this.b;
        String B = ohbVar.B();
        if (TextUtils.equals(B, ohbVar.E())) {
            B = null;
        }
        ohbVar.e0(ohbVar.g0 == 0 ? B : null);
        jad jadVar = ohbVar.W0;
        if (jadVar != null) {
            ohbVar.U1 = 0.0f;
            jadVar.b(false, 0.0f);
        }
        ohbVar.m0(true);
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        int i = I0.a;
        ohb ohbVar = this.b;
        ohbVar.Z = i;
        ohbVar.a0 = I0.b;
        ohbVar.b0 = I0.c;
        ohbVar.c0 = I0.d;
        ohbVar.n.requestLayout();
        return e9d.b;
    }
}
