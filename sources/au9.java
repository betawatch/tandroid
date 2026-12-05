// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class au9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ fu9 a;

    public au9(fu9 fu9Var) {
        this.a = fu9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        fu9 fu9Var = this.a;
        ju9 ju9Var = fu9Var.j;
        if (cameraCaptureSession == fu9Var.z) {
            if (fu9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == fu9Var.T) {
                    fu9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !fu9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !fu9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        ju9Var.b("torch result confirmed: enabled=" + fu9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + fu9Var.Q + ", retries=" + fu9Var.R);
                        fu9Var.P = false;
                    } else {
                        int i2 = fu9Var.Q;
                        if (i2 == 3 && (i = fu9Var.R) == 0) {
                            fu9Var.R = i + 1;
                            fu9Var.Q = 0;
                            ju9Var.b("torch result not applied; rebuilding request: enabled=" + fu9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            fu9Var.a();
                        } else if (i2 >= 6) {
                            ju9Var.b("torch result failed: enabled=" + fu9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + fu9Var.R);
                            fu9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= fu9Var.Y0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (fu9Var.X0 == 0) {
                fu9Var.X0 = l.longValue();
                fu9Var.Z0 = 1L;
            } else {
                long longValue = l.longValue() - fu9Var.Y0;
                fu9Var.b1++;
                fu9Var.c1 += longValue;
                double d = longValue;
                fu9Var.d1 = (d * d) + fu9Var.d1;
                long j = fu9Var.e1;
                if (j == 0 || longValue < j) {
                    fu9Var.e1 = longValue;
                }
                fu9Var.f1 = Math.max(fu9Var.f1, longValue);
                if (longValue > 50000000) {
                    fu9Var.g1++;
                }
                if (longValue > 100000000) {
                    fu9Var.h1++;
                }
                fu9Var.Z0++;
            }
            long j2 = fu9Var.a1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                fu9Var.i1++;
                fu9Var.j1 += j3;
                fu9Var.k1 = Math.max(fu9Var.k1, j3);
            }
            fu9Var.a1 = elapsedRealtimeNanos;
            fu9Var.Y0 = l.longValue();
            long longValue2 = l.longValue() - fu9Var.X0;
            if (longValue2 >= 3000000000L) {
                float f = ((fu9Var.Z0 - 1) * 1.0E9f) / longValue2;
                tv9 tv9Var = fu9Var.I;
                byte b = tv9Var == null ? (byte) 0 : tv9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) fu9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(fu9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(fu9.d(fu9Var.c1, fu9Var.b1));
                sb.append(", min=");
                sb.append(fu9Var.e1 / 1000000.0f);
                sb.append(", max=");
                sb.append(fu9Var.f1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(fu9.V(fu9Var.d1, fu9Var.c1, fu9Var.b1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(fu9Var.g1);
                sb.append(", over100ms=");
                sb.append(fu9Var.h1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(fu9.d(fu9Var.j1, fu9Var.i1));
                sb.append(", max=");
                sb.append(fu9Var.k1 / 1000000.0f);
                sb.append("}");
                ju9Var.b(sb.toString());
                fu9Var.O();
                fu9Var.X0 = l.longValue();
                fu9Var.Y0 = l.longValue();
                fu9Var.Z0 = 1L;
                fu9Var.a1 = elapsedRealtimeNanos;
            }
        }
    }
}
