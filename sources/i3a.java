// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class i3a extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3a b;

    public /* synthetic */ i3a(o3a o3aVar, byte b) {
        this.a = b;
        this.b = o3aVar;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        o3a o3aVar = this.b;
        switch (b) {
            case 0:
                o3aVar.H(cameraDevice);
                break;
            default:
                o3aVar.H(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.v0.contains(cameraDevice));
                if (!this.b.v0.contains(cameraDevice)) {
                    o3a o3aVar = this.b;
                    if (cameraDevice != o3aVar.r0) {
                        boolean z = (!o3aVar.V || this.b.Z || this.b.W) ? false : true;
                        o3a o3aVar2 = this.b;
                        if (o3aVar2.y == cameraDevice) {
                            o3aVar2.k();
                            o3aVar2 = this.b;
                            o3aVar2.y = null;
                        }
                        o3aVar2.l(cameraDevice, 1);
                        if (z) {
                            this.b.O(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        o3aVar.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                o3a o3aVar3 = this.b;
                r3a r3aVar = o3aVar3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = o3aVar3.v0;
                sb.append(arrayList.contains(cameraDevice));
                r3aVar.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    o3aVar3.C(cameraDevice, "disconnected", null);
                    break;
                } else {
                    cameraDevice.close();
                    break;
                }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        o3a o3aVar = this.b;
        switch (b) {
            case 0:
                r3a r3aVar = o3aVar.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(o3a.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = o3aVar.v0;
                sb.append(arrayList.contains(cameraDevice));
                r3aVar.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != o3aVar.r0) {
                        if (o3aVar.y == cameraDevice) {
                            o3aVar.k();
                            o3aVar.y = null;
                        }
                        o3aVar.l(cameraDevice, 1);
                        o3aVar.O(new IllegalStateException("Camera device error: " + o3a.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        o3aVar.C(cameraDevice, "error=" + o3a.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                r3a r3aVar2 = o3aVar.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(o3a.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = o3aVar.v0;
                sb2.append(arrayList2.contains(cameraDevice));
                r3aVar2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    o3aVar.C(cameraDevice, "error=" + o3a.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + o3a.e(i) + " (" + i + ")"));
                    break;
                } else {
                    cameraDevice.close();
                    break;
                }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        switch (this.a) {
            case 0:
                r3a r3aVar = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(o3a.y(this.b.G0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + o3a.y(this.b.I0);
                } else {
                    str = "";
                }
                sb.append(str);
                r3aVar.b(sb.toString());
                if (this.b.V) {
                    o3a o3aVar = this.b;
                    if (!o3aVar.W) {
                        o3aVar.y = cameraDevice;
                        if (!o3aVar.n0) {
                            o3aVar.r();
                            break;
                        } else if (o3aVar.y0 == null && o3aVar.r0 != null) {
                            o3aVar.s();
                            break;
                        } else {
                            o3aVar.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                o3a o3aVar2 = this.b;
                o3aVar2.l(cameraDevice, o3aVar2.W ? 2 : 1);
                break;
            default:
                if (this.b.V && !this.b.Z) {
                    o3a o3aVar3 = this.b;
                    if (o3aVar3.n0 && o3aVar3.s0 != null && cameraDevice.getId().equals(this.b.s0.a)) {
                        o3a o3aVar4 = this.b;
                        o3aVar4.r0 = cameraDevice;
                        o3aVar4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.s0.b + ", elapsedMs=" + o3a.y(this.b.B0));
                        o3a o3aVar5 = this.b;
                        if (o3aVar5.y != null && o3aVar5.z == null && !o3aVar5.W) {
                            o3aVar5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.s();
                            break;
                        }
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                break;
        }
    }
}
