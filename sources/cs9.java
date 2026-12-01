// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cs9 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is9 b;

    public /* synthetic */ cs9(is9 is9Var, byte b) {
        this.a = b;
        this.b = is9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        is9 is9Var = this.b;
        switch (b) {
            case 0:
                if (is9Var.A == cameraCaptureSession) {
                    is9Var.A = null;
                    is9Var.C = null;
                    is9Var.m0 = false;
                    break;
                }
                break;
            default:
                if (is9Var.z == cameraCaptureSession) {
                    is9Var.z = null;
                    is9Var.B = null;
                    is9Var.P = false;
                    is9Var.j.b("capture session closed");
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
                is9 is9Var = this.b;
                if (is9Var.k0 && is9Var.o0 != null && cameraCaptureSession.getDevice() == is9Var.o0) {
                    is9Var.y("standby session configuration failed", null, true);
                    break;
                }
                break;
            default:
                cameraCaptureSession.close();
                is9 is9Var2 = this.b;
                if (is9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    is9 is9Var3 = this.b;
                    if (device == is9Var3.y) {
                        if (is9Var3.z == cameraCaptureSession) {
                            is9Var3.z = null;
                            is9Var3.B = null;
                        }
                        if (is9Var3.U) {
                            is9 is9Var4 = this.b;
                            if (is9Var4.y != null && !is9Var4.Y) {
                                is9 is9Var5 = this.b;
                                if (!is9Var5.k0) {
                                    if (is9Var5.I != xt9.c) {
                                        is9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        is9Var5.z("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    is9Var5.y("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        is9Var2 = is9Var3;
                    }
                }
                is9Var2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        fs9 fs9Var;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    is9 is9Var = this.b;
                    if (is9Var.k0 && is9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        is9 is9Var2 = this.b;
                        CameraDevice cameraDevice = is9Var2.o0;
                        if (device == cameraDevice && (surface = is9Var2.u) != null && (fs9Var = is9Var2.p0) != null) {
                            try {
                                is9Var2.A = cameraCaptureSession;
                                is9Var2.C = is9Var2.u(cameraDevice, surface, fs9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                is9 is9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, is9Var3.r1, is9Var3.n);
                                is9 is9Var4 = this.b;
                                is9Var4.m0 = true;
                                is9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + is9.x(this.b.E0));
                                this.b.n();
                                return;
                            } catch (Exception e) {
                                this.b.y("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    is9 is9Var5 = this.b;
                    CameraDevice cameraDevice2 = is9Var5.y;
                    if (device2 == cameraDevice2) {
                        is9Var5.z = cameraCaptureSession;
                        try {
                            is9Var5.F = is9Var5.G;
                            if (cameraDevice2 == null || is9Var5.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            is9Var5.B = is9Var5.u(cameraDevice2, is9Var5.t, is9Var5.g(), true, true);
                            ss9 ss9Var = this.b.v;
                            if (ss9Var != null) {
                                Handler handler = ss9Var.u;
                                if (ss9Var.r0 && handler != null) {
                                    handler.post(new ps9(ss9Var, (byte) 0));
                                }
                            }
                            is9 is9Var6 = this.b;
                            boolean z = is9Var6.k0 && is9Var6.q0 != null;
                            boolean z2 = is9Var6.W && !z;
                            CameraCaptureSession cameraCaptureSession2 = is9Var6.z;
                            CaptureRequest.Builder builder = is9Var6.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), is9Var6.r1, is9Var6.n);
                            }
                            is9 is9Var7 = this.b;
                            if (is9Var7.k0) {
                                is9Var7.l0 = true;
                            }
                            if (!z) {
                                is9Var7.W = false;
                            }
                            if (z2) {
                                is9Var7.V = false;
                            }
                            is9Var7.X = z2;
                            ms9 ms9Var = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(is9.x(this.b.E0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(is9.x(this.b.C0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + is9.x(this.b.F0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            ms9Var.b(sb.toString());
                            is9 is9Var8 = this.b;
                            is9Var8.c.post(new xr9(is9Var8, (byte) 4));
                            is9 is9Var9 = this.b;
                            wm8 wm8Var = is9Var9.k;
                            vt9 vt9Var = is9Var9.F;
                            wt9 wt9Var = is9Var9.H;
                            xt9 xt9Var = is9Var9.I;
                            Size size = is9Var9.q;
                            is9 is9Var10 = this.b;
                            ((cu9) wm8Var.b).i.post(new zu6((Object) wm8Var, (Object) new es9(vt9Var, wt9Var, xt9Var, size, is9Var10.N, is9Var10.E()), z2, (byte) 20));
                            is9 is9Var11 = this.b;
                            if (z) {
                                is9Var11.n();
                                return;
                            }
                            vt9 vt9Var2 = is9Var11.E;
                            is9 is9Var12 = this.b;
                            if (vt9Var2 != is9Var12.F) {
                                is9Var12.Y(is9Var12.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            is9 is9Var13 = this.b;
                            if (is9Var13.k0) {
                                is9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (is9Var13.I == xt9.c) {
                                is9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                is9Var13.M(e2);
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
