// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class br9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ gr9 a;

    public br9(gr9 gr9Var) {
        this.a = gr9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        gr9 gr9Var = this.a;
        kr9 kr9Var = gr9Var.j;
        if (cameraCaptureSession == gr9Var.z) {
            if (gr9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == gr9Var.T) {
                    gr9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !gr9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !gr9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        kr9Var.b("torch result confirmed: enabled=" + gr9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + gr9Var.Q + ", retries=" + gr9Var.R);
                        gr9Var.P = false;
                    } else {
                        int i2 = gr9Var.Q;
                        if (i2 == 3 && (i = gr9Var.R) == 0) {
                            gr9Var.R = i + 1;
                            gr9Var.Q = 0;
                            kr9Var.b("torch result not applied; rebuilding request: enabled=" + gr9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            gr9Var.a();
                        } else if (i2 >= 6) {
                            kr9Var.b("torch result failed: enabled=" + gr9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + gr9Var.R);
                            gr9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= gr9Var.W0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (gr9Var.V0 == 0) {
                gr9Var.V0 = l.longValue();
                gr9Var.X0 = 1L;
            } else {
                long longValue = l.longValue() - gr9Var.W0;
                gr9Var.Z0++;
                gr9Var.a1 += longValue;
                double d = longValue;
                gr9Var.b1 = (d * d) + gr9Var.b1;
                long j = gr9Var.c1;
                if (j == 0 || longValue < j) {
                    gr9Var.c1 = longValue;
                }
                gr9Var.d1 = Math.max(gr9Var.d1, longValue);
                if (longValue > 50000000) {
                    gr9Var.e1++;
                }
                if (longValue > 100000000) {
                    gr9Var.f1++;
                }
                gr9Var.X0++;
            }
            long j2 = gr9Var.Y0;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                gr9Var.g1++;
                gr9Var.h1 += j3;
                gr9Var.i1 = Math.max(gr9Var.i1, j3);
            }
            gr9Var.Y0 = elapsedRealtimeNanos;
            gr9Var.W0 = l.longValue();
            long longValue2 = l.longValue() - gr9Var.V0;
            if (longValue2 >= 3000000000L) {
                float f = ((gr9Var.X0 - 1) * 1.0E9f) / longValue2;
                vs9 vs9Var = gr9Var.I;
                byte b = vs9Var == null ? (byte) 0 : vs9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) gr9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(gr9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(gr9.d(gr9Var.a1, gr9Var.Z0));
                sb.append(", min=");
                sb.append(gr9Var.c1 / 1000000.0f);
                sb.append(", max=");
                sb.append(gr9Var.d1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(gr9.U(gr9Var.b1, gr9Var.a1, gr9Var.Z0));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(gr9Var.e1);
                sb.append(", over100ms=");
                sb.append(gr9Var.f1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(gr9.d(gr9Var.h1, gr9Var.g1));
                sb.append(", max=");
                sb.append(gr9Var.i1 / 1000000.0f);
                sb.append("}");
                kr9Var.b(sb.toString());
                gr9Var.N();
                gr9Var.V0 = l.longValue();
                gr9Var.W0 = l.longValue();
                gr9Var.X0 = 1L;
                gr9Var.Y0 = elapsedRealtimeNanos;
            }
        }
    }
}
