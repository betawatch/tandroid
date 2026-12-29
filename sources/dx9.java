// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class dx9 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;

    public /* synthetic */ dx9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                if (ix9Var.A == cameraCaptureSession) {
                    ix9Var.A = null;
                    ix9Var.C = null;
                    ix9Var.q0 = false;
                    break;
                }
                break;
            default:
                if (ix9Var.z == cameraCaptureSession) {
                    ix9Var.z = null;
                    ix9Var.B = null;
                    ix9Var.Q = false;
                    ix9Var.j.b("capture session closed");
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
                    ix9 ix9Var = this.b;
                    if (device == ix9Var.s0) {
                        ix9Var.z("standby session configuration failed", null, true);
                        break;
                    }
                }
                break;
            default:
                cameraCaptureSession.close();
                ix9 ix9Var2 = this.b;
                if (ix9Var2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    ix9 ix9Var3 = this.b;
                    if (device2 == ix9Var3.y) {
                        if (ix9Var3.z == cameraCaptureSession) {
                            ix9Var3.z = null;
                            ix9Var3.B = null;
                        }
                        if (ix9Var3.V) {
                            ix9 ix9Var4 = this.b;
                            if (ix9Var4.y != null && !ix9Var4.Z) {
                                boolean z = this.b.n0;
                                ix9 ix9Var5 = this.b;
                                if (!z) {
                                    if (ix9Var5.I != ez9.c) {
                                        ix9Var5.R(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        ix9Var5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    ix9Var5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        ix9Var2 = ix9Var3;
                    }
                }
                ix9Var2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        gx9 gx9Var;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    ix9 ix9Var = this.b;
                    CameraDevice cameraDevice = ix9Var.s0;
                    if (device == cameraDevice && (surface = ix9Var.u) != null && (gx9Var = ix9Var.t0) != null) {
                        try {
                            ix9Var.A = cameraCaptureSession;
                            ix9Var.C = ix9Var.v(cameraDevice, surface, gx9Var, false, true);
                            CaptureRequest build = this.b.C.build();
                            ix9 ix9Var2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, ix9Var2.B1, ix9Var2.n);
                            ix9 ix9Var3 = this.b;
                            ix9Var3.q0 = true;
                            ix9Var3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + ix9.y(this.b.I0));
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
                    ix9 ix9Var4 = this.b;
                    CameraDevice cameraDevice2 = ix9Var4.y;
                    if (device2 == cameraDevice2) {
                        ix9Var4.z = cameraCaptureSession;
                        try {
                            ix9Var4.F = ix9Var4.G;
                            if (cameraDevice2 == null || ix9Var4.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            ix9Var4.B = ix9Var4.v(cameraDevice2, ix9Var4.t, ix9Var4.g(), true, true);
                            yx9 yx9Var = this.b.v;
                            if (yx9Var != null) {
                                Handler handler = yx9Var.E;
                                if (yx9Var.W0 && handler != null) {
                                    handler.post(new ux9(yx9Var, (byte) 5));
                                }
                            }
                            boolean z = this.b.n0 && this.b.u0 != null;
                            ix9 ix9Var5 = this.b;
                            boolean z2 = ix9Var5.X && !z;
                            CameraCaptureSession cameraCaptureSession2 = ix9Var5.z;
                            CaptureRequest.Builder builder = ix9Var5.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), ix9Var5.B1, ix9Var5.n);
                            }
                            boolean z3 = this.b.e0;
                            ix9 ix9Var6 = this.b;
                            if (z3) {
                                ix9Var6.Z();
                            } else {
                                ix9Var6.n.removeCallbacks(ix9Var6.p1);
                                ix9 ix9Var7 = this.b;
                                ix9Var7.n.postDelayed(ix9Var7.p1, 2000L);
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
                            lx9 lx9Var = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(ix9.y(this.b.I0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(ix9.y(this.b.G0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + ix9.y(this.b.J0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            lx9Var.b(sb.toString());
                            ix9 ix9Var8 = this.b;
                            ix9Var8.c.post(new ww9(ix9Var8, (byte) 4));
                            ix9 ix9Var9 = this.b;
                            v87 v87Var = ix9Var9.k;
                            cz9 cz9Var = ix9Var9.F;
                            dz9 dz9Var = ix9Var9.H;
                            ez9 ez9Var = ix9Var9.I;
                            Size size = ix9Var9.q;
                            ix9 ix9Var10 = this.b;
                            ((iz9) v87Var.b).i.post(new kz6((Object) v87Var, (Object) new fx9(cz9Var, dz9Var, ez9Var, size, ix9Var10.N, ix9Var10.I()), z2, (byte) 22));
                            ix9 ix9Var11 = this.b;
                            if (z) {
                                ix9Var11.o();
                                return;
                            }
                            cz9 cz9Var2 = ix9Var11.E;
                            ix9 ix9Var12 = this.b;
                            if (cz9Var2 != ix9Var12.F) {
                                ix9Var12.d0(ix9Var12.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            ix9 ix9Var13 = this.b;
                            if (z4) {
                                ix9Var13.z("active request submission failed", e2, false);
                                return;
                            } else if (ix9Var13.I == ez9.c) {
                                ix9Var13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                ix9Var13.R(e2);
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
