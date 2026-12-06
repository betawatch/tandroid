// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ku9 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu9 b;

    public /* synthetic */ ku9(qu9 qu9Var, byte b) {
        this.a = b;
        this.b = qu9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        qu9 qu9Var = this.b;
        switch (b) {
            case 0:
                if (qu9Var.A == cameraCaptureSession) {
                    qu9Var.A = null;
                    qu9Var.C = null;
                    qu9Var.o0 = false;
                    break;
                }
                break;
            default:
                if (qu9Var.z == cameraCaptureSession) {
                    qu9Var.z = null;
                    qu9Var.B = null;
                    qu9Var.P = false;
                    qu9Var.j.b("capture session closed");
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
                qu9 qu9Var = this.b;
                if (qu9Var.m0 && qu9Var.q0 != null && cameraCaptureSession.getDevice() == qu9Var.q0) {
                    qu9Var.z("standby session configuration failed", null, true);
                    break;
                }
                break;
            default:
                cameraCaptureSession.close();
                qu9 qu9Var2 = this.b;
                if (qu9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    qu9 qu9Var3 = this.b;
                    if (device == qu9Var3.y) {
                        if (qu9Var3.z == cameraCaptureSession) {
                            qu9Var3.z = null;
                            qu9Var3.B = null;
                        }
                        if (qu9Var3.U) {
                            qu9 qu9Var4 = this.b;
                            if (qu9Var4.y != null && !qu9Var4.Y) {
                                qu9 qu9Var5 = this.b;
                                if (!qu9Var5.m0) {
                                    if (qu9Var5.I != ew9.c) {
                                        qu9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        qu9Var5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    qu9Var5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        qu9Var2 = qu9Var3;
                    }
                }
                qu9Var2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        nu9 nu9Var;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    qu9 qu9Var = this.b;
                    if (qu9Var.m0 && qu9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        qu9 qu9Var2 = this.b;
                        CameraDevice cameraDevice = qu9Var2.q0;
                        if (device == cameraDevice && (surface = qu9Var2.u) != null && (nu9Var = qu9Var2.r0) != null) {
                            try {
                                qu9Var2.A = cameraCaptureSession;
                                qu9Var2.C = qu9Var2.v(cameraDevice, surface, nu9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                qu9 qu9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, qu9Var3.u1, qu9Var3.n);
                                qu9 qu9Var4 = this.b;
                                qu9Var4.o0 = true;
                                qu9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + qu9.y(this.b.G0));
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
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    qu9 qu9Var5 = this.b;
                    CameraDevice cameraDevice2 = qu9Var5.y;
                    if (device2 == cameraDevice2) {
                        qu9Var5.z = cameraCaptureSession;
                        try {
                            qu9Var5.F = qu9Var5.G;
                            if (cameraDevice2 == null || qu9Var5.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            qu9Var5.B = qu9Var5.v(cameraDevice2, qu9Var5.t, qu9Var5.g(), true, true);
                            zu9 zu9Var = this.b.v;
                            if (zu9Var != null) {
                                Handler handler = zu9Var.u;
                                if (zu9Var.r0 && handler != null) {
                                    handler.post(new wu9(zu9Var, (byte) 0));
                                }
                            }
                            qu9 qu9Var6 = this.b;
                            boolean z = qu9Var6.m0 && qu9Var6.s0 != null;
                            boolean z2 = qu9Var6.W && !z;
                            CameraCaptureSession cameraCaptureSession2 = qu9Var6.z;
                            CaptureRequest.Builder builder = qu9Var6.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), qu9Var6.u1, qu9Var6.n);
                            }
                            boolean z3 = this.b.d0;
                            qu9 qu9Var7 = this.b;
                            if (z3) {
                                qu9Var7.W();
                            } else {
                                qu9Var7.n.removeCallbacks(qu9Var7.n1);
                                qu9 qu9Var8 = this.b;
                                qu9Var8.n.postDelayed(qu9Var8.n1, 2000L);
                            }
                            qu9 qu9Var9 = this.b;
                            if (qu9Var9.m0) {
                                qu9Var9.n0 = true;
                            }
                            if (!z) {
                                qu9Var9.W = false;
                            }
                            if (z2) {
                                qu9Var9.V = false;
                            }
                            qu9Var9.X = z2;
                            uu9 uu9Var = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(qu9.y(this.b.G0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(qu9.y(this.b.E0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + qu9.y(this.b.H0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            uu9Var.b(sb.toString());
                            qu9 qu9Var10 = this.b;
                            qu9Var10.c.post(new fu9(qu9Var10, (byte) 4));
                            qu9 qu9Var11 = this.b;
                            sg9 sg9Var = qu9Var11.k;
                            cw9 cw9Var = qu9Var11.F;
                            dw9 dw9Var = qu9Var11.H;
                            ew9 ew9Var = qu9Var11.I;
                            Size size = qu9Var11.q;
                            qu9 qu9Var12 = this.b;
                            ((jw9) sg9Var.b).i.post(new jw6((Object) sg9Var, (Object) new mu9(cw9Var, dw9Var, ew9Var, size, qu9Var12.N, qu9Var12.F()), z2, (byte) 21));
                            qu9 qu9Var13 = this.b;
                            if (z) {
                                qu9Var13.o();
                                return;
                            }
                            cw9 cw9Var2 = qu9Var13.E;
                            qu9 qu9Var14 = this.b;
                            if (cw9Var2 != qu9Var14.F) {
                                qu9Var14.a0(qu9Var14.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            qu9 qu9Var15 = this.b;
                            if (qu9Var15.m0) {
                                qu9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (qu9Var15.I == ew9.c) {
                                qu9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                qu9Var15.N(e2);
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
