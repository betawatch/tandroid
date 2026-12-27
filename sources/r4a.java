// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class r4a extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4a b;

    public /* synthetic */ r4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                if (w4aVar.A == cameraCaptureSession) {
                    w4aVar.A = null;
                    w4aVar.C = null;
                    w4aVar.q0 = false;
                    break;
                }
                break;
            default:
                if (w4aVar.z == cameraCaptureSession) {
                    w4aVar.z = null;
                    w4aVar.B = null;
                    w4aVar.Q = false;
                    w4aVar.j.b("capture session closed");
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
                    w4a w4aVar = this.b;
                    if (device == w4aVar.s0) {
                        w4aVar.z("standby session configuration failed", null, true);
                        break;
                    }
                }
                break;
            default:
                cameraCaptureSession.close();
                w4a w4aVar2 = this.b;
                if (w4aVar2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    w4a w4aVar3 = this.b;
                    if (device2 == w4aVar3.y) {
                        if (w4aVar3.z == cameraCaptureSession) {
                            w4aVar3.z = null;
                            w4aVar3.B = null;
                        }
                        if (w4aVar3.V) {
                            w4a w4aVar4 = this.b;
                            if (w4aVar4.y != null && !w4aVar4.Z) {
                                boolean z = this.b.n0;
                                w4a w4aVar5 = this.b;
                                if (!z) {
                                    if (w4aVar5.I != t6a.c) {
                                        w4aVar5.R(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        w4aVar5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    w4aVar5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        w4aVar2 = w4aVar3;
                    }
                }
                w4aVar2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        u4a u4aVar;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    w4a w4aVar = this.b;
                    CameraDevice cameraDevice = w4aVar.s0;
                    if (device == cameraDevice && (surface = w4aVar.u) != null && (u4aVar = w4aVar.t0) != null) {
                        try {
                            w4aVar.A = cameraCaptureSession;
                            w4aVar.C = w4aVar.v(cameraDevice, surface, u4aVar, false, true);
                            CaptureRequest build = this.b.C.build();
                            w4a w4aVar2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, w4aVar2.B1, w4aVar2.n);
                            w4a w4aVar3 = this.b;
                            w4aVar3.q0 = true;
                            w4aVar3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + w4a.y(this.b.I0));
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
                    w4a w4aVar4 = this.b;
                    CameraDevice cameraDevice2 = w4aVar4.y;
                    if (device2 == cameraDevice2) {
                        w4aVar4.z = cameraCaptureSession;
                        try {
                            w4aVar4.F = w4aVar4.G;
                            if (cameraDevice2 == null || w4aVar4.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            w4aVar4.B = w4aVar4.v(cameraDevice2, w4aVar4.t, w4aVar4.g(), true, true);
                            m5a m5aVar = this.b.v;
                            if (m5aVar != null) {
                                Handler handler = m5aVar.E;
                                if (m5aVar.W0 && handler != null) {
                                    handler.post(new i5a(m5aVar, (byte) 5));
                                }
                            }
                            boolean z = this.b.n0 && this.b.u0 != null;
                            w4a w4aVar5 = this.b;
                            boolean z2 = w4aVar5.X && !z;
                            CameraCaptureSession cameraCaptureSession2 = w4aVar5.z;
                            CaptureRequest.Builder builder = w4aVar5.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), w4aVar5.B1, w4aVar5.n);
                            }
                            boolean z3 = this.b.e0;
                            w4a w4aVar6 = this.b;
                            if (z3) {
                                w4aVar6.Z();
                            } else {
                                w4aVar6.n.removeCallbacks(w4aVar6.p1);
                                w4a w4aVar7 = this.b;
                                w4aVar7.n.postDelayed(w4aVar7.p1, 2000L);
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
                            z4a z4aVar = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(w4a.y(this.b.I0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(w4a.y(this.b.G0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + w4a.y(this.b.J0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            z4aVar.b(sb.toString());
                            w4a w4aVar8 = this.b;
                            w4aVar8.c.post(new k4a(w4aVar8, (byte) 4));
                            w4a w4aVar9 = this.b;
                            qs8 qs8Var = w4aVar9.k;
                            r6a r6aVar = w4aVar9.F;
                            s6a s6aVar = w4aVar9.H;
                            t6a t6aVar = w4aVar9.I;
                            Size size = w4aVar9.q;
                            w4a w4aVar10 = this.b;
                            ((y6a) qs8Var.b).i.post(new y47((Object) qs8Var, (Object) new t4a(r6aVar, s6aVar, t6aVar, size, w4aVar10.N, w4aVar10.I()), z2, (byte) 22));
                            w4a w4aVar11 = this.b;
                            if (z) {
                                w4aVar11.o();
                                return;
                            }
                            r6a r6aVar2 = w4aVar11.E;
                            w4a w4aVar12 = this.b;
                            if (r6aVar2 != w4aVar12.F) {
                                w4aVar12.d0(w4aVar12.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            w4a w4aVar13 = this.b;
                            if (z4) {
                                w4aVar13.z("active request submission failed", e2, false);
                                return;
                            } else if (w4aVar13.I == t6a.c) {
                                w4aVar13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                w4aVar13.R(e2);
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
