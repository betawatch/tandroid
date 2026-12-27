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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class btb implements CameraView.CameraViewDelegate, ve, yhe, tqb, v68, k9f, zrb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ btb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        int i = J0.a;
        nub nubVar = this.b;
        nubVar.c0 = i;
        nubVar.d0 = J0.b;
        nubVar.e0 = J0.c;
        nubVar.f0 = J0.d;
        nubVar.n.requestLayout();
        return h8f.b;
    }

    @Override // yhe
    public final void a(co4 co4Var) {
        vqb vqbVar;
        h17 h17Var;
        if (co4Var == null || (vqbVar = this.b.O1) == null || (h17Var = vqbVar.a1) == null) {
            return;
        }
        co4Var.c(new gk3((Object) h17Var, (byte) 6));
    }

    @Override // k9f
    public final void b(float f) {
        nub nubVar = this.b;
        stb stbVar = nubVar.F0;
        if (stbVar != null) {
            nubVar.X1 = f;
            stbVar.setZoom(f);
        }
        nubVar.j0(true);
    }

    @Override // zrb
    public final void c(final osb osbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, yob yobVar, final ubb ubbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = osbVar.b;
                nub nubVar = this.b;
                if (nubVar.O1 != null) {
                    nubVar.b1.x(5, true);
                    nubVar.O1.E0 = osbVar;
                    int i3 = nubVar.c;
                    int i4 = ssb.a;
                    SerializedData serializedData = new SerializedData(true);
                    ssb.c(serializedData, osbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    ssb.c(serializedData2, osbVar);
                    wp7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    vqb vqbVar = nubVar.O1;
                    vqbVar.G0 = z3;
                    vqbVar.H0 = z2;
                    vqbVar.F0.clear();
                    nubVar.O1.F0.addAll(arrayList);
                    vqb vqbVar2 = nubVar.O1;
                    vqbVar2.l = true;
                    vqbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = nubVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            vqb vqbVar3 = (vqb) obj;
                            vqbVar3.E0 = osbVar;
                            ArrayList arrayList3 = vqbVar3.F0;
                            vqbVar3.G0 = z3;
                            vqbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            vqbVar3.l = true;
                            vqbVar3.v0 = inputPeer;
                        }
                    }
                    nubVar.g(new yob(nubVar, yobVar, (byte) 18));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final nub nubVar2 = this.b;
                a2h.b(strArr, strArr, new ege() { // from class: atb
                    @Override // ege
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final nub nubVar3 = nub.this;
                        int i5 = nubVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ubb ubbVar2 = ubbVar;
                        if (!booleanValue) {
                            ubbVar2.run();
                            return;
                        }
                        stb stbVar = nubVar3.F0;
                        if (stbVar == null || stbVar.isFrontface()) {
                            z5 = true;
                            z6 = true;
                        } else {
                            z6 = false;
                            z5 = true;
                        }
                        final rhd rhdVar = new rhd();
                        rhdVar.privacy_rules = new ArrayList<>();
                        rhdVar.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer2 = inputPeer;
                        rhdVar.peer = inputPeer2 == null ? new TLRPC.TL_inputPeerSelf() : inputPeer2;
                        final long e = (inputPeer2 == null || (inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) ? aee.h(i5).e() : cm3.m(inputPeer2);
                        rhdVar.privacy_rules.addAll(osbVar.b);
                        rhdVar.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        rhdVar.rtmp_stream = z7;
                        rhdVar.messages_enabled = Boolean.valueOf(z);
                        rhdVar.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(rhdVar, new RequestDelegate() { // from class: etb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                an.h3(new veb(nub.this, tLObject, rhdVar, z7, e, z6, tL_error, ubbVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // tqb
    public final Bitmap i(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vqb vqbVar = null;
        nub nubVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nubVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                vqb vqbVar2 = nubVar.O1;
                if (vqbVar2 == null || vqbVar2.g || ((vqbVar2.n && !vqbVar2.u) || !vqbVar2.c)) {
                    vqbVar = vqbVar2;
                } else {
                    wp7.w1(nubVar.c).S1().w.b(nubVar.O1);
                    nubVar.O1 = null;
                }
                if (vqbVar != null && (vqbVar.o || vqbVar.g || (vqbVar.n && !vqbVar.u))) {
                    nubVar.p(true);
                    break;
                } else {
                    nubVar.J(0, true);
                    break;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nubVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nubVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nubVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    lk4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = nubVar.c;
                vqb vqbVar3 = nubVar.O1;
                if (vqbVar3 != null) {
                    vqbVar3.D0 = wp7.w1(i2).s5();
                    nubVar.Z1 = !nubVar.O1.c;
                    nubVar.g(null);
                    nubVar.j();
                    nubVar.k();
                    nubVar.x();
                    vqb vqbVar4 = nubVar.O1;
                    vqbVar4.i(true);
                    vqbVar4.C0 = nubVar.g1.getText();
                    nubVar.O1 = null;
                    nubVar.W(vqbVar4, true);
                    qx3 qx3Var = wp7.w1(i2).S1().w;
                    if (vqbVar4.c) {
                        qx3Var.d(vqbVar4);
                    } else {
                        ArrayList arrayList = qx3Var.b;
                        if (!vqbVar4.u) {
                            qx3Var.e(vqbVar4);
                            vqbVar4.b = Utilities.b.nextLong();
                            px3 px3Var = new px3(vqbVar4);
                            arrayList.remove(vqbVar4);
                            arrayList.add(0, vqbVar4);
                            qx3Var.a(px3Var);
                        }
                    }
                    nubVar.J(0, true);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        nub nubVar = this.b;
        String B = nubVar.B();
        if (TextUtils.equals(B, nubVar.E())) {
            B = null;
        }
        nubVar.e0(nubVar.j0 == 0 ? B : null);
        l9f l9fVar = nubVar.Z0;
        if (l9fVar != null) {
            nubVar.X1 = 0.0f;
            l9fVar.b(false, 0.0f);
        }
        nubVar.m0(true);
    }
}
