// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gv9 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv9 b;

    public /* synthetic */ gv9(mv9 mv9Var, byte b) {
        this.a = b;
        this.b = mv9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        mv9 mv9Var = this.b;
        switch (b) {
            case 0:
                if (mv9Var.A == cameraCaptureSession) {
                    mv9Var.A = null;
                    mv9Var.C = null;
                    mv9Var.o0 = false;
                    break;
                }
                break;
            default:
                if (mv9Var.z == cameraCaptureSession) {
                    mv9Var.z = null;
                    mv9Var.B = null;
                    mv9Var.P = false;
                    mv9Var.j.b("capture session closed");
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
                mv9 mv9Var = this.b;
                if (mv9Var.m0 && mv9Var.q0 != null && cameraCaptureSession.getDevice() == mv9Var.q0) {
                    mv9Var.z("standby session configuration failed", null, true);
                    break;
                }
                break;
            default:
                cameraCaptureSession.close();
                mv9 mv9Var2 = this.b;
                if (mv9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    mv9 mv9Var3 = this.b;
                    if (device == mv9Var3.y) {
                        if (mv9Var3.z == cameraCaptureSession) {
                            mv9Var3.z = null;
                            mv9Var3.B = null;
                        }
                        if (mv9Var3.U) {
                            mv9 mv9Var4 = this.b;
                            if (mv9Var4.y != null && !mv9Var4.Y) {
                                mv9 mv9Var5 = this.b;
                                if (!mv9Var5.m0) {
                                    if (mv9Var5.I != ax9.c) {
                                        mv9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        mv9Var5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    mv9Var5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        mv9Var2 = mv9Var3;
                    }
                }
                mv9Var2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        jv9 jv9Var;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    mv9 mv9Var = this.b;
                    if (mv9Var.m0 && mv9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        mv9 mv9Var2 = this.b;
                        CameraDevice cameraDevice = mv9Var2.q0;
                        if (device == cameraDevice && (surface = mv9Var2.u) != null && (jv9Var = mv9Var2.r0) != null) {
                            try {
                                mv9Var2.A = cameraCaptureSession;
                                mv9Var2.C = mv9Var2.v(cameraDevice, surface, jv9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                mv9 mv9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, mv9Var3.u1, mv9Var3.n);
                                mv9 mv9Var4 = this.b;
                                mv9Var4.o0 = true;
                                mv9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + mv9.y(this.b.G0));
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
                    mv9 mv9Var5 = this.b;
                    CameraDevice cameraDevice2 = mv9Var5.y;
                    if (device2 == cameraDevice2) {
                        mv9Var5.z = cameraCaptureSession;
                        try {
                            mv9Var5.F = mv9Var5.G;
                            if (cameraDevice2 == null || mv9Var5.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            mv9Var5.B = mv9Var5.v(cameraDevice2, mv9Var5.t, mv9Var5.g(), true, true);
                            vv9 vv9Var = this.b.v;
                            if (vv9Var != null) {
                                Handler handler = vv9Var.u;
                                if (vv9Var.r0 && handler != null) {
                                    handler.post(new sv9(vv9Var, (byte) 0));
                                }
                            }
                            mv9 mv9Var6 = this.b;
                            boolean z = mv9Var6.m0 && mv9Var6.s0 != null;
                            boolean z2 = mv9Var6.W && !z;
                            CameraCaptureSession cameraCaptureSession2 = mv9Var6.z;
                            CaptureRequest.Builder builder = mv9Var6.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), mv9Var6.u1, mv9Var6.n);
                            }
                            boolean z3 = this.b.d0;
                            mv9 mv9Var7 = this.b;
                            if (z3) {
                                mv9Var7.W();
                            } else {
                                mv9Var7.n.removeCallbacks(mv9Var7.n1);
                                mv9 mv9Var8 = this.b;
                                mv9Var8.n.postDelayed(mv9Var8.n1, 2000L);
                            }
                            mv9 mv9Var9 = this.b;
                            if (mv9Var9.m0) {
                                mv9Var9.n0 = true;
                            }
                            if (!z) {
                                mv9Var9.W = false;
                            }
                            if (z2) {
                                mv9Var9.V = false;
                            }
                            mv9Var9.X = z2;
                            qv9 qv9Var = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(mv9.y(this.b.G0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(mv9.y(this.b.E0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + mv9.y(this.b.H0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            qv9Var.b(sb.toString());
                            mv9 mv9Var10 = this.b;
                            mv9Var10.c.post(new bv9(mv9Var10, (byte) 4));
                            mv9 mv9Var11 = this.b;
                            dk9 dk9Var = mv9Var11.k;
                            yw9 yw9Var = mv9Var11.F;
                            zw9 zw9Var = mv9Var11.H;
                            ax9 ax9Var = mv9Var11.I;
                            Size size = mv9Var11.q;
                            mv9 mv9Var12 = this.b;
                            ((fx9) dk9Var.b).i.post(new ox6((Object) dk9Var, (Object) new iv9(yw9Var, zw9Var, ax9Var, size, mv9Var12.N, mv9Var12.F()), z2, (byte) 22));
                            mv9 mv9Var13 = this.b;
                            if (z) {
                                mv9Var13.o();
                                return;
                            }
                            yw9 yw9Var2 = mv9Var13.E;
                            mv9 mv9Var14 = this.b;
                            if (yw9Var2 != mv9Var14.F) {
                                mv9Var14.a0(mv9Var14.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            mv9 mv9Var15 = this.b;
                            if (mv9Var15.m0) {
                                mv9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (mv9Var15.I == ax9.c) {
                                mv9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                mv9Var15.N(e2);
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
