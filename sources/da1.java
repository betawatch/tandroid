// default package

import android.os.Handler;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class da1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ da1(cx2 cx2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = cx2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        je4 je4Var;
        je4 je4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                cx2 cx2Var = (cx2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                ex2 ex2Var = cx2Var.b;
                ex2Var.f0 = false;
                ex2Var.g0 = str;
                if (str == null) {
                    ex2Var.g0 = "";
                }
                ex2Var.h0 = z;
                ex2Var.f(z2, true);
                break;
            case 2:
                qc4 qc4Var = (qc4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                tc4 tc4Var = qc4Var.d;
                if (z3) {
                    tc4Var.n.remove(str2);
                } else {
                    tc4Var.h.remove(str2);
                }
                rn5 rn5Var = qc4Var.d.F;
                if (rn5Var != null) {
                    Utilities.d.c(new rs1((Object) rn5Var, rn5Var.a, (Object) str2, z3, (byte) 5));
                }
                tc4 tc4Var2 = qc4Var.d;
                if (!z4) {
                    int i = tc4Var2.r - 1;
                    tc4Var2.r = i;
                    if (i < 1 && (je4Var = (je4) tc4Var2.e.poll()) != null) {
                        qc4Var.d.r++;
                        je4Var.c();
                        break;
                    }
                } else {
                    int i2 = tc4Var2.s - 1;
                    tc4Var2.s = i2;
                    if (i2 < 1 && (je4Var2 = (je4) tc4Var2.f.poll()) != null) {
                        qc4Var.d.s++;
                        je4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                gfc gfcVar = (gfc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                h45 h45Var = cVar.c;
                if (h45Var == null || !TextUtils.equals(h45Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.E(z5, z6, false, new p((Object) cVar, (Object) gfcVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 4:
                go7 go7Var = (go7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                zn7 zn7Var = go7Var.a;
                gl.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        e31.b0(zn7Var).k(false).j();
                        break;
                    } else {
                        e31.b0(zn7Var).i(sc6.M0(2131749108, null)).j();
                        break;
                    }
                } else {
                    e31.b0(zn7Var).i(sc6.M0(2131743312, null)).j();
                    break;
                }
            case 5:
                ns9 ns9Var = (ns9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = ns9Var.w;
                if (!z11 && (nativeInstance = ns9Var.P) == nativeInstance2 && !z9 && !ns9Var.h) {
                    if (!z10) {
                        h01 h01Var = ns9Var.Y;
                        if (h01Var != null) {
                            h01Var.k();
                            ns9Var.Y = null;
                        }
                        ns9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && ns9Var.Y == null) {
                        h01 h01Var2 = new h01(ns9Var.e, ns9Var.f, ns9Var.k(), ns9Var.P, new gs9(ns9Var, nativeInstance));
                        ns9Var.Y = h01Var2;
                        h01Var2.b.post(new odc((byte) 6, h01Var2, a.o()));
                        ns9Var.N();
                        h01 h01Var3 = ns9Var.Y;
                        Handler handler = h01Var3.b;
                        yz0 yz0Var = h01Var3.d;
                        Objects.requireNonNull(yz0Var);
                        handler.post(new hz0(yz0Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                krc krcVar = (krc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((qkc) krcVar.c).d(z12, z13);
                break;
        }
    }

    public /* synthetic */ da1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ da1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
