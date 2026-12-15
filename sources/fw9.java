// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fw9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ jw9 a;

    public fw9(jw9 jw9Var) {
        this.a = jw9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        jw9 jw9Var = this.a;
        nw9 nw9Var = jw9Var.j;
        if (cameraCaptureSession == jw9Var.z) {
            if (jw9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == jw9Var.T) {
                    jw9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !jw9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !jw9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        nw9Var.b("torch result confirmed: enabled=" + jw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + jw9Var.Q + ", retries=" + jw9Var.R);
                        jw9Var.P = false;
                    } else {
                        int i2 = jw9Var.Q;
                        if (i2 == 3 && (i = jw9Var.R) == 0) {
                            jw9Var.R = i + 1;
                            jw9Var.Q = 0;
                            nw9Var.b("torch result not applied; rebuilding request: enabled=" + jw9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            jw9Var.a();
                        } else if (i2 >= 6) {
                            nw9Var.b("torch result failed: enabled=" + jw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + jw9Var.R);
                            jw9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= jw9Var.Y0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (jw9Var.X0 == 0) {
                jw9Var.X0 = l.longValue();
                jw9Var.Z0 = 1L;
            } else {
                long longValue = l.longValue() - jw9Var.Y0;
                jw9Var.b1++;
                jw9Var.c1 += longValue;
                double d = longValue;
                jw9Var.d1 = (d * d) + jw9Var.d1;
                long j = jw9Var.e1;
                if (j == 0 || longValue < j) {
                    jw9Var.e1 = longValue;
                }
                jw9Var.f1 = Math.max(jw9Var.f1, longValue);
                if (longValue > 50000000) {
                    jw9Var.g1++;
                }
                if (longValue > 100000000) {
                    jw9Var.h1++;
                }
                jw9Var.Z0++;
            }
            long j2 = jw9Var.a1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                jw9Var.i1++;
                jw9Var.j1 += j3;
                jw9Var.k1 = Math.max(jw9Var.k1, j3);
            }
            jw9Var.a1 = elapsedRealtimeNanos;
            jw9Var.Y0 = l.longValue();
            long longValue2 = l.longValue() - jw9Var.X0;
            if (longValue2 >= 3000000000L) {
                float f = ((jw9Var.Z0 - 1) * 1.0E9f) / longValue2;
                xx9 xx9Var = jw9Var.I;
                byte b = xx9Var == null ? (byte) 0 : xx9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) jw9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(jw9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(jw9.d(jw9Var.c1, jw9Var.b1));
                sb.append(", min=");
                sb.append(jw9Var.e1 / 1000000.0f);
                sb.append(", max=");
                sb.append(jw9Var.f1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(jw9.V(jw9Var.d1, jw9Var.c1, jw9Var.b1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(jw9Var.g1);
                sb.append(", over100ms=");
                sb.append(jw9Var.h1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(jw9.d(jw9Var.j1, jw9Var.i1));
                sb.append(", max=");
                sb.append(jw9Var.k1 / 1000000.0f);
                sb.append("}");
                nw9Var.b(sb.toString());
                jw9Var.O();
                jw9Var.X0 = l.longValue();
                jw9Var.Y0 = l.longValue();
                jw9Var.Z0 = 1L;
                jw9Var.a1 = elapsedRealtimeNanos;
            }
        }
    }
}
