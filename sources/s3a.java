// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class s3a extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;

    public /* synthetic */ s3a(x3a x3aVar, byte b) {
        this.a = b;
        this.b = x3aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        x3a x3aVar = this.b;
        switch (b) {
            case 0:
                if (x3aVar.A == cameraCaptureSession) {
                    x3aVar.A = null;
                    x3aVar.C = null;
                    x3aVar.q0 = false;
                    break;
                }
                break;
            default:
                if (x3aVar.z == cameraCaptureSession) {
                    x3aVar.z = null;
                    x3aVar.B = null;
                    x3aVar.Q = false;
                    x3aVar.j.b("capture session closed");
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                if (this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    x3a x3aVar = this.b;
                    if (device == x3aVar.s0) {
                        x3aVar.z("standby session configuration failed", null, true);
                        break;
                    }
                }
                break;
            default:
                cameraCaptureSession.close();
                x3a x3aVar2 = this.b;
                if (x3aVar2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    x3a x3aVar3 = this.b;
                    if (device2 == x3aVar3.y) {
                        if (x3aVar3.z == cameraCaptureSession) {
                            x3aVar3.z = null;
                            x3aVar3.B = null;
                        }
                        if (x3aVar3.V) {
                            x3a x3aVar4 = this.b;
                            if (x3aVar4.y != null && !x3aVar4.Z) {
                                boolean z = this.b.n0;
                                x3a x3aVar5 = this.b;
                                if (!z) {
                                    if (x3aVar5.I != t5a.c) {
                                        x3aVar5.R(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        x3aVar5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    x3aVar5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        x3aVar2 = x3aVar3;
                    }
                }
                x3aVar2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        v3a v3aVar;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    x3a x3aVar = this.b;
                    CameraDevice cameraDevice = x3aVar.s0;
                    if (device == cameraDevice && (surface = x3aVar.u) != null && (v3aVar = x3aVar.t0) != null) {
                        try {
                            x3aVar.A = cameraCaptureSession;
                            x3aVar.C = x3aVar.v(cameraDevice, surface, v3aVar, false, true);
                            CaptureRequest build = this.b.C.build();
                            x3a x3aVar2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, x3aVar2.B1, x3aVar2.n);
                            x3a x3aVar3 = this.b;
                            x3aVar3.q0 = true;
                            x3aVar3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + x3a.y(this.b.I0));
                            this.b.o();
                            return;
                        } catch (Exception e) {
                            this.b.z("standby request submission failed", e, true);
                            return;
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.V && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    x3a x3aVar4 = this.b;
                    CameraDevice cameraDevice2 = x3aVar4.y;
                    if (device2 == cameraDevice2) {
                        x3aVar4.z = cameraCaptureSession;
                        try {
                            x3aVar4.F = x3aVar4.G;
                            if (cameraDevice2 == null || x3aVar4.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            x3aVar4.B = x3aVar4.v(cameraDevice2, x3aVar4.t, x3aVar4.g(), true, true);
                            n4a n4aVar = this.b.v;
                            if (n4aVar != null) {
                                Handler handler = n4aVar.E;
                                if (n4aVar.W0 && handler != null) {
                                    handler.post(new j4a(n4aVar, (byte) 5));
                                }
                            }
                            boolean z = this.b.n0 && this.b.u0 != null;
                            x3a x3aVar5 = this.b;
                            boolean z2 = x3aVar5.X && !z;
                            CameraCaptureSession cameraCaptureSession2 = x3aVar5.z;
                            CaptureRequest.Builder builder = x3aVar5.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), x3aVar5.B1, x3aVar5.n);
                            }
                            boolean z3 = this.b.e0;
                            x3a x3aVar6 = this.b;
                            if (z3) {
                                x3aVar6.Z();
                            } else {
                                x3aVar6.n.removeCallbacks(x3aVar6.p1);
                                x3a x3aVar7 = this.b;
                                x3aVar7.n.postDelayed(x3aVar7.p1, 2000L);
                            }
                            if (this.b.n0) {
                                this.b.p0 = true;
                            }
                            if (!z) {
                                this.b.X = false;
                            }
                            if (z2) {
                                this.b.W = false;
                            }
                            this.b.Y = z2;
                            a4a a4aVar = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(x3a.y(this.b.I0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(x3a.y(this.b.G0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + x3a.y(this.b.J0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            a4aVar.b(sb.toString());
                            x3a x3aVar8 = this.b;
                            x3aVar8.c.post(new l3a(x3aVar8, (byte) 4));
                            x3a x3aVar9 = this.b;
                            qr8 qr8Var = x3aVar9.k;
                            r5a r5aVar = x3aVar9.F;
                            s5a s5aVar = x3aVar9.H;
                            t5a t5aVar = x3aVar9.I;
                            Size size = x3aVar9.q;
                            x3a x3aVar10 = this.b;
                            ((y5a) qr8Var.b).i.post(new k47((Object) qr8Var, (Object) new u3a(r5aVar, s5aVar, t5aVar, size, x3aVar10.N, x3aVar10.I()), z2, (byte) 22));
                            x3a x3aVar11 = this.b;
                            if (z) {
                                x3aVar11.o();
                                return;
                            }
                            r5a r5aVar2 = x3aVar11.E;
                            x3a x3aVar12 = this.b;
                            if (r5aVar2 != x3aVar12.F) {
                                x3aVar12.d0(x3aVar12.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            x3a x3aVar13 = this.b;
                            if (z4) {
                                x3aVar13.z("active request submission failed", e2, false);
                                return;
                            } else if (x3aVar13.I == t5a.c) {
                                x3aVar13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                x3aVar13.R(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
