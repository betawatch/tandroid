// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class j3a extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3a b;

    public /* synthetic */ j3a(o3a o3aVar, byte b) {
        this.a = b;
        this.b = o3aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        o3a o3aVar = this.b;
        switch (b) {
            case 0:
                if (o3aVar.A == cameraCaptureSession) {
                    o3aVar.A = null;
                    o3aVar.C = null;
                    o3aVar.p0 = false;
                    break;
                }
                break;
            default:
                if (o3aVar.z == cameraCaptureSession) {
                    o3aVar.z = null;
                    o3aVar.B = null;
                    o3aVar.Q = false;
                    o3aVar.j.b("capture session closed");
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
                o3a o3aVar = this.b;
                if (o3aVar.n0 && o3aVar.r0 != null && cameraCaptureSession.getDevice() == o3aVar.r0) {
                    o3aVar.z("standby session configuration failed", null, true);
                    break;
                }
                break;
            default:
                cameraCaptureSession.close();
                o3a o3aVar2 = this.b;
                if (o3aVar2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    o3a o3aVar3 = this.b;
                    if (device == o3aVar3.y) {
                        if (o3aVar3.z == cameraCaptureSession) {
                            o3aVar3.z = null;
                            o3aVar3.B = null;
                        }
                        if (o3aVar3.V) {
                            o3a o3aVar4 = this.b;
                            if (o3aVar4.y != null && !o3aVar4.Z) {
                                o3a o3aVar5 = this.b;
                                if (!o3aVar5.n0) {
                                    if (o3aVar5.I != m5a.c) {
                                        o3aVar5.P(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        o3aVar5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    o3aVar5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        o3aVar2 = o3aVar3;
                    }
                }
                o3aVar2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        m3a m3aVar;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V) {
                    o3a o3aVar = this.b;
                    if (o3aVar.n0 && o3aVar.r0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        o3a o3aVar2 = this.b;
                        CameraDevice cameraDevice = o3aVar2.r0;
                        if (device == cameraDevice && (surface = o3aVar2.u) != null && (m3aVar = o3aVar2.s0) != null) {
                            try {
                                o3aVar2.A = cameraCaptureSession;
                                o3aVar2.C = o3aVar2.v(cameraDevice, surface, m3aVar, false, true);
                                CaptureRequest build = this.b.C.build();
                                o3a o3aVar3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, o3aVar3.A1, o3aVar3.n);
                                o3a o3aVar4 = this.b;
                                o3aVar4.p0 = true;
                                o3aVar4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + o3a.y(this.b.H0));
                                this.b.o();
                                return;
                            } catch (Exception e) {
                                this.b.z("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.V && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    o3a o3aVar5 = this.b;
                    CameraDevice cameraDevice2 = o3aVar5.y;
                    if (device2 == cameraDevice2) {
                        o3aVar5.z = cameraCaptureSession;
                        try {
                            o3aVar5.F = o3aVar5.G;
                            if (cameraDevice2 == null || o3aVar5.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            o3aVar5.B = o3aVar5.v(cameraDevice2, o3aVar5.t, o3aVar5.g(), true, true);
                            g4a g4aVar = this.b.v;
                            if (g4aVar != null) {
                                Handler handler = g4aVar.E;
                                if (g4aVar.W0 && handler != null) {
                                    handler.post(new c4a(g4aVar, (byte) 5));
                                }
                            }
                            o3a o3aVar6 = this.b;
                            boolean z = o3aVar6.n0 && o3aVar6.t0 != null;
                            boolean z2 = o3aVar6.X && !z;
                            CameraCaptureSession cameraCaptureSession2 = o3aVar6.z;
                            CaptureRequest.Builder builder = o3aVar6.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), o3aVar6.A1, o3aVar6.n);
                            }
                            boolean z3 = this.b.e0;
                            o3a o3aVar7 = this.b;
                            if (z3) {
                                o3aVar7.X();
                            } else {
                                o3aVar7.n.removeCallbacks(o3aVar7.o1);
                                o3a o3aVar8 = this.b;
                                o3aVar8.n.postDelayed(o3aVar8.o1, 2000L);
                            }
                            o3a o3aVar9 = this.b;
                            if (o3aVar9.n0) {
                                o3aVar9.o0 = true;
                            }
                            if (!z) {
                                o3aVar9.X = false;
                            }
                            if (z2) {
                                o3aVar9.W = false;
                            }
                            o3aVar9.Y = z2;
                            r3a r3aVar = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(o3a.y(this.b.H0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(o3a.y(this.b.F0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + o3a.y(this.b.I0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            r3aVar.b(sb.toString());
                            o3a o3aVar10 = this.b;
                            o3aVar10.c.post(new c3a(o3aVar10, (byte) 4));
                            o3a o3aVar11 = this.b;
                            pf9 pf9Var = o3aVar11.k;
                            k5a k5aVar = o3aVar11.F;
                            l5a l5aVar = o3aVar11.H;
                            m5a m5aVar = o3aVar11.I;
                            Size size = o3aVar11.q;
                            o3a o3aVar12 = this.b;
                            ((r5a) pf9Var.b).i.post(new w37((Object) pf9Var, (Object) new l3a(k5aVar, l5aVar, m5aVar, size, o3aVar12.N, o3aVar12.G()), z2, (byte) 22));
                            o3a o3aVar13 = this.b;
                            if (z) {
                                o3aVar13.o();
                                return;
                            }
                            k5a k5aVar2 = o3aVar13.E;
                            o3a o3aVar14 = this.b;
                            if (k5aVar2 != o3aVar14.F) {
                                o3aVar14.b0(o3aVar14.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            o3a o3aVar15 = this.b;
                            if (o3aVar15.n0) {
                                o3aVar15.z("active request submission failed", e2, false);
                                return;
                            } else if (o3aVar15.I == m5a.c) {
                                o3aVar15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                o3aVar15.P(e2);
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
