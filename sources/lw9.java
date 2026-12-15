// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class lw9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ pw9 a;

    public lw9(pw9 pw9Var) {
        this.a = pw9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        pw9 pw9Var = this.a;
        tw9 tw9Var = pw9Var.j;
        if (cameraCaptureSession == pw9Var.z) {
            if (pw9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == pw9Var.T) {
                    pw9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !pw9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !pw9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        tw9Var.b("torch result confirmed: enabled=" + pw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + pw9Var.Q + ", retries=" + pw9Var.R);
                        pw9Var.P = false;
                    } else {
                        int i2 = pw9Var.Q;
                        if (i2 == 3 && (i = pw9Var.R) == 0) {
                            pw9Var.R = i + 1;
                            pw9Var.Q = 0;
                            tw9Var.b("torch result not applied; rebuilding request: enabled=" + pw9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            pw9Var.a();
                        } else if (i2 >= 6) {
                            tw9Var.b("torch result failed: enabled=" + pw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + pw9Var.R);
                            pw9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= pw9Var.Y0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (pw9Var.X0 == 0) {
                pw9Var.X0 = l.longValue();
                pw9Var.Z0 = 1L;
            } else {
                long longValue = l.longValue() - pw9Var.Y0;
                pw9Var.b1++;
                pw9Var.c1 += longValue;
                double d = longValue;
                pw9Var.d1 = (d * d) + pw9Var.d1;
                long j = pw9Var.e1;
                if (j == 0 || longValue < j) {
                    pw9Var.e1 = longValue;
                }
                pw9Var.f1 = Math.max(pw9Var.f1, longValue);
                if (longValue > 50000000) {
                    pw9Var.g1++;
                }
                if (longValue > 100000000) {
                    pw9Var.h1++;
                }
                pw9Var.Z0++;
            }
            long j2 = pw9Var.a1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                pw9Var.i1++;
                pw9Var.j1 += j3;
                pw9Var.k1 = Math.max(pw9Var.k1, j3);
            }
            pw9Var.a1 = elapsedRealtimeNanos;
            pw9Var.Y0 = l.longValue();
            long longValue2 = l.longValue() - pw9Var.X0;
            if (longValue2 >= 3000000000L) {
                float f = ((pw9Var.Z0 - 1) * 1.0E9f) / longValue2;
                dy9 dy9Var = pw9Var.I;
                byte b = dy9Var == null ? (byte) 0 : dy9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) pw9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(pw9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(pw9.d(pw9Var.c1, pw9Var.b1));
                sb.append(", min=");
                sb.append(pw9Var.e1 / 1000000.0f);
                sb.append(", max=");
                sb.append(pw9Var.f1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(pw9.V(pw9Var.d1, pw9Var.c1, pw9Var.b1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(pw9Var.g1);
                sb.append(", over100ms=");
                sb.append(pw9Var.h1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(pw9.d(pw9Var.j1, pw9Var.i1));
                sb.append(", max=");
                sb.append(pw9Var.k1 / 1000000.0f);
                sb.append("}");
                tw9Var.b(sb.toString());
                pw9Var.O();
                pw9Var.X0 = l.longValue();
                pw9Var.Y0 = l.longValue();
                pw9Var.Z0 = 1L;
                pw9Var.a1 = elapsedRealtimeNanos;
            }
        }
    }
}
