// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class fs9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ ks9 a;

    public fs9(ks9 ks9Var) {
        this.a = ks9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        ks9 ks9Var = this.a;
        os9 os9Var = ks9Var.j;
        if (cameraCaptureSession == ks9Var.z) {
            if (ks9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == ks9Var.T) {
                    ks9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !ks9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !ks9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        os9Var.b("torch result confirmed: enabled=" + ks9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + ks9Var.Q + ", retries=" + ks9Var.R);
                        ks9Var.P = false;
                    } else {
                        int i2 = ks9Var.Q;
                        if (i2 == 3 && (i = ks9Var.R) == 0) {
                            ks9Var.R = i + 1;
                            ks9Var.Q = 0;
                            os9Var.b("torch result not applied; rebuilding request: enabled=" + ks9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            ks9Var.a();
                        } else if (i2 >= 6) {
                            os9Var.b("torch result failed: enabled=" + ks9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + ks9Var.R);
                            ks9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= ks9Var.W0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (ks9Var.V0 == 0) {
                ks9Var.V0 = l.longValue();
                ks9Var.X0 = 1L;
            } else {
                long longValue = l.longValue() - ks9Var.W0;
                ks9Var.Z0++;
                ks9Var.a1 += longValue;
                double d = longValue;
                ks9Var.b1 = (d * d) + ks9Var.b1;
                long j = ks9Var.c1;
                if (j == 0 || longValue < j) {
                    ks9Var.c1 = longValue;
                }
                ks9Var.d1 = Math.max(ks9Var.d1, longValue);
                if (longValue > 50000000) {
                    ks9Var.e1++;
                }
                if (longValue > 100000000) {
                    ks9Var.f1++;
                }
                ks9Var.X0++;
            }
            long j2 = ks9Var.Y0;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                ks9Var.g1++;
                ks9Var.h1 += j3;
                ks9Var.i1 = Math.max(ks9Var.i1, j3);
            }
            ks9Var.Y0 = elapsedRealtimeNanos;
            ks9Var.W0 = l.longValue();
            long longValue2 = l.longValue() - ks9Var.V0;
            if (longValue2 >= 3000000000L) {
                float f = ((ks9Var.X0 - 1) * 1.0E9f) / longValue2;
                yt9 yt9Var = ks9Var.I;
                byte b = yt9Var == null ? (byte) 0 : yt9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) ks9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(ks9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(ks9.d(ks9Var.a1, ks9Var.Z0));
                sb.append(", min=");
                sb.append(ks9Var.c1 / 1000000.0f);
                sb.append(", max=");
                sb.append(ks9Var.d1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(ks9.U(ks9Var.b1, ks9Var.a1, ks9Var.Z0));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(ks9Var.e1);
                sb.append(", over100ms=");
                sb.append(ks9Var.f1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(ks9.d(ks9Var.h1, ks9Var.g1));
                sb.append(", max=");
                sb.append(ks9Var.i1 / 1000000.0f);
                sb.append("}");
                os9Var.b(sb.toString());
                ks9Var.N();
                ks9Var.V0 = l.longValue();
                ks9Var.W0 = l.longValue();
                ks9Var.X0 = 1L;
                ks9Var.Y0 = elapsedRealtimeNanos;
            }
        }
    }
}
