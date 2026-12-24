// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class gy9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ ky9 a;

    public gy9(ky9 ky9Var) {
        this.a = ky9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        ky9 ky9Var = this.a;
        oy9 oy9Var = ky9Var.j;
        if (cameraCaptureSession == ky9Var.z) {
            if (ky9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == ky9Var.T) {
                    ky9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !ky9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !ky9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        oy9Var.b("torch result confirmed: enabled=" + ky9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + ky9Var.Q + ", retries=" + ky9Var.R);
                        ky9Var.P = false;
                    } else {
                        int i2 = ky9Var.Q;
                        if (i2 == 3 && (i = ky9Var.R) == 0) {
                            ky9Var.R = i + 1;
                            ky9Var.Q = 0;
                            oy9Var.b("torch result not applied; rebuilding request: enabled=" + ky9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            ky9Var.a();
                        } else if (i2 >= 6) {
                            oy9Var.b("torch result failed: enabled=" + ky9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + ky9Var.R);
                            ky9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= ky9Var.Y0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (ky9Var.X0 == 0) {
                ky9Var.X0 = l.longValue();
                ky9Var.Z0 = 1L;
            } else {
                long longValue = l.longValue() - ky9Var.Y0;
                ky9Var.b1++;
                ky9Var.c1 += longValue;
                double d = longValue;
                ky9Var.d1 = (d * d) + ky9Var.d1;
                long j = ky9Var.e1;
                if (j == 0 || longValue < j) {
                    ky9Var.e1 = longValue;
                }
                ky9Var.f1 = Math.max(ky9Var.f1, longValue);
                if (longValue > 50000000) {
                    ky9Var.g1++;
                }
                if (longValue > 100000000) {
                    ky9Var.h1++;
                }
                ky9Var.Z0++;
            }
            long j2 = ky9Var.a1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                ky9Var.i1++;
                ky9Var.j1 += j3;
                ky9Var.k1 = Math.max(ky9Var.k1, j3);
            }
            ky9Var.a1 = elapsedRealtimeNanos;
            ky9Var.Y0 = l.longValue();
            long longValue2 = l.longValue() - ky9Var.X0;
            if (longValue2 >= 3000000000L) {
                float f = ((ky9Var.Z0 - 1) * 1.0E9f) / longValue2;
                xz9 xz9Var = ky9Var.I;
                byte b = xz9Var == null ? (byte) 0 : xz9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) ky9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(ky9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(ky9.d(ky9Var.c1, ky9Var.b1));
                sb.append(", min=");
                sb.append(ky9Var.e1 / 1000000.0f);
                sb.append(", max=");
                sb.append(ky9Var.f1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(ky9.V(ky9Var.d1, ky9Var.c1, ky9Var.b1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(ky9Var.g1);
                sb.append(", over100ms=");
                sb.append(ky9Var.h1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(ky9.d(ky9Var.j1, ky9Var.i1));
                sb.append(", max=");
                sb.append(ky9Var.k1 / 1000000.0f);
                sb.append("}");
                oy9Var.b(sb.toString());
                ky9Var.O();
                ky9Var.X0 = l.longValue();
                ky9Var.Y0 = l.longValue();
                ky9Var.Z0 = 1L;
                ky9Var.a1 = elapsedRealtimeNanos;
            }
        }
    }
}
