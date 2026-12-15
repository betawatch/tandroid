// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class jw9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ nw9 a;

    public jw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        nw9 nw9Var = this.a;
        rw9 rw9Var = nw9Var.j;
        if (cameraCaptureSession == nw9Var.z) {
            if (nw9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == nw9Var.T) {
                    nw9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !nw9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !nw9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        rw9Var.b("torch result confirmed: enabled=" + nw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + nw9Var.Q + ", retries=" + nw9Var.R);
                        nw9Var.P = false;
                    } else {
                        int i2 = nw9Var.Q;
                        if (i2 == 3 && (i = nw9Var.R) == 0) {
                            nw9Var.R = i + 1;
                            nw9Var.Q = 0;
                            rw9Var.b("torch result not applied; rebuilding request: enabled=" + nw9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            nw9Var.a();
                        } else if (i2 >= 6) {
                            rw9Var.b("torch result failed: enabled=" + nw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + nw9Var.R);
                            nw9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= nw9Var.Y0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (nw9Var.X0 == 0) {
                nw9Var.X0 = l.longValue();
                nw9Var.Z0 = 1L;
            } else {
                long longValue = l.longValue() - nw9Var.Y0;
                nw9Var.b1++;
                nw9Var.c1 += longValue;
                double d = longValue;
                nw9Var.d1 = (d * d) + nw9Var.d1;
                long j = nw9Var.e1;
                if (j == 0 || longValue < j) {
                    nw9Var.e1 = longValue;
                }
                nw9Var.f1 = Math.max(nw9Var.f1, longValue);
                if (longValue > 50000000) {
                    nw9Var.g1++;
                }
                if (longValue > 100000000) {
                    nw9Var.h1++;
                }
                nw9Var.Z0++;
            }
            long j2 = nw9Var.a1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                nw9Var.i1++;
                nw9Var.j1 += j3;
                nw9Var.k1 = Math.max(nw9Var.k1, j3);
            }
            nw9Var.a1 = elapsedRealtimeNanos;
            nw9Var.Y0 = l.longValue();
            long longValue2 = l.longValue() - nw9Var.X0;
            if (longValue2 >= 3000000000L) {
                float f = ((nw9Var.Z0 - 1) * 1.0E9f) / longValue2;
                by9 by9Var = nw9Var.I;
                byte b = by9Var == null ? (byte) 0 : by9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) nw9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(nw9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(nw9.d(nw9Var.c1, nw9Var.b1));
                sb.append(", min=");
                sb.append(nw9Var.e1 / 1000000.0f);
                sb.append(", max=");
                sb.append(nw9Var.f1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(nw9.V(nw9Var.d1, nw9Var.c1, nw9Var.b1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(nw9Var.g1);
                sb.append(", over100ms=");
                sb.append(nw9Var.h1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(nw9.d(nw9Var.j1, nw9Var.i1));
                sb.append(", max=");
                sb.append(nw9Var.k1 / 1000000.0f);
                sb.append("}");
                rw9Var.b(sb.toString());
                nw9Var.O();
                nw9Var.X0 = l.longValue();
                nw9Var.Y0 = l.longValue();
                nw9Var.Z0 = 1L;
                nw9Var.a1 = elapsedRealtimeNanos;
            }
        }
    }
}
