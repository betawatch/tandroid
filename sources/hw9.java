// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class hw9 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;

    public /* synthetic */ hw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                if (mw9Var.A == cameraCaptureSession) {
                    mw9Var.A = null;
                    mw9Var.C = null;
                    mw9Var.o0 = false;
                    break;
                }
                break;
            default:
                if (mw9Var.z == cameraCaptureSession) {
                    mw9Var.z = null;
                    mw9Var.B = null;
                    mw9Var.P = false;
                    mw9Var.j.b("capture session closed");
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
                mw9 mw9Var = this.b;
                if (mw9Var.m0 && mw9Var.q0 != null && cameraCaptureSession.getDevice() == mw9Var.q0) {
                    mw9Var.z("standby session configuration failed", null, true);
                    break;
                }
                break;
            default:
                cameraCaptureSession.close();
                mw9 mw9Var2 = this.b;
                if (mw9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    mw9 mw9Var3 = this.b;
                    if (device == mw9Var3.y) {
                        if (mw9Var3.z == cameraCaptureSession) {
                            mw9Var3.z = null;
                            mw9Var3.B = null;
                        }
                        if (mw9Var3.U) {
                            mw9 mw9Var4 = this.b;
                            if (mw9Var4.y != null && !mw9Var4.Y) {
                                mw9 mw9Var5 = this.b;
                                if (!mw9Var5.m0) {
                                    if (mw9Var5.I != ay9.c) {
                                        mw9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                        break;
                                    } else {
                                        mw9Var5.A("60 fps session configuration failed", null);
                                        break;
                                    }
                                } else {
                                    mw9Var5.z("active session configuration failed", null, false);
                                    break;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        break;
                    } else {
                        mw9Var2 = mw9Var3;
                    }
                }
                mw9Var2.j.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        kw9 kw9Var;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    mw9 mw9Var = this.b;
                    if (mw9Var.m0 && mw9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        mw9 mw9Var2 = this.b;
                        CameraDevice cameraDevice = mw9Var2.q0;
                        if (device == cameraDevice && (surface = mw9Var2.u) != null && (kw9Var = mw9Var2.r0) != null) {
                            try {
                                mw9Var2.A = cameraCaptureSession;
                                mw9Var2.C = mw9Var2.v(cameraDevice, surface, kw9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                mw9 mw9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, mw9Var3.u1, mw9Var3.n);
                                mw9 mw9Var4 = this.b;
                                mw9Var4.o0 = true;
                                mw9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + mw9.y(this.b.G0));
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
                    mw9 mw9Var5 = this.b;
                    CameraDevice cameraDevice2 = mw9Var5.y;
                    if (device2 == cameraDevice2) {
                        mw9Var5.z = cameraCaptureSession;
                        try {
                            mw9Var5.F = mw9Var5.G;
                            if (cameraDevice2 == null || mw9Var5.t == null) {
                                throw new IllegalStateException("Camera request surfaces are unavailable");
                            }
                            mw9Var5.B = mw9Var5.v(cameraDevice2, mw9Var5.t, mw9Var5.g(), true, true);
                            vw9 vw9Var = this.b.v;
                            if (vw9Var != null) {
                                Handler handler = vw9Var.u;
                                if (vw9Var.r0 && handler != null) {
                                    handler.post(new sw9(vw9Var, (byte) 0));
                                }
                            }
                            mw9 mw9Var6 = this.b;
                            boolean z = mw9Var6.m0 && mw9Var6.s0 != null;
                            boolean z2 = mw9Var6.W && !z;
                            CameraCaptureSession cameraCaptureSession2 = mw9Var6.z;
                            CaptureRequest.Builder builder = mw9Var6.B;
                            if (cameraCaptureSession2 != null && builder != null) {
                                cameraCaptureSession2.setRepeatingRequest(builder.build(), mw9Var6.u1, mw9Var6.n);
                            }
                            boolean z3 = this.b.d0;
                            mw9 mw9Var7 = this.b;
                            if (z3) {
                                mw9Var7.W();
                            } else {
                                mw9Var7.n.removeCallbacks(mw9Var7.n1);
                                mw9 mw9Var8 = this.b;
                                mw9Var8.n.postDelayed(mw9Var8.n1, 2000L);
                            }
                            mw9 mw9Var9 = this.b;
                            if (mw9Var9.m0) {
                                mw9Var9.n0 = true;
                            }
                            if (!z) {
                                mw9Var9.W = false;
                            }
                            if (z2) {
                                mw9Var9.V = false;
                            }
                            mw9Var9.X = z2;
                            qw9 qw9Var = this.b.j;
                            StringBuilder sb = new StringBuilder("capture session configured: facing=");
                            sb.append(this.b.F);
                            sb.append(", fpsRange=");
                            sb.append(this.b.J);
                            sb.append(", elapsedMs=");
                            sb.append(mw9.y(this.b.G0));
                            sb.append(", segmentElapsedMs=");
                            sb.append(mw9.y(this.b.E0));
                            if (z2) {
                                str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + mw9.y(this.b.H0);
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            qw9Var.b(sb.toString());
                            mw9 mw9Var10 = this.b;
                            mw9Var10.c.post(new cw9(mw9Var10, (byte) 4));
                            mw9 mw9Var11 = this.b;
                            r89 r89Var = mw9Var11.k;
                            yx9 yx9Var = mw9Var11.F;
                            zx9 zx9Var = mw9Var11.H;
                            ay9 ay9Var = mw9Var11.I;
                            Size size = mw9Var11.q;
                            mw9 mw9Var12 = this.b;
                            ((fy9) r89Var.b).i.post(new hy6((Object) r89Var, (Object) new jw9(yx9Var, zx9Var, ay9Var, size, mw9Var12.N, mw9Var12.F()), z2, (byte) 21));
                            mw9 mw9Var13 = this.b;
                            if (z) {
                                mw9Var13.o();
                                return;
                            }
                            yx9 yx9Var2 = mw9Var13.E;
                            mw9 mw9Var14 = this.b;
                            if (yx9Var2 != mw9Var14.F) {
                                mw9Var14.a0(mw9Var14.E);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            mw9 mw9Var15 = this.b;
                            if (mw9Var15.m0) {
                                mw9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (mw9Var15.I == ay9.c) {
                                mw9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                mw9Var15.N(e2);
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
