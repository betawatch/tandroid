// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class kv9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ ov9 a;

    public kv9(ov9 ov9Var) {
        this.a = ov9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        ov9 ov9Var = this.a;
        rv9 rv9Var = ov9Var.j;
        if (cameraCaptureSession == ov9Var.z) {
            if (ov9Var.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == ov9Var.U) {
                    ov9Var.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !ov9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !ov9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        rv9Var.b("torch result confirmed: enabled=" + ov9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + ov9Var.R + ", retries=" + ov9Var.S);
                        ov9Var.Q = false;
                    } else {
                        int i2 = ov9Var.R;
                        if (i2 == 3 && (i = ov9Var.S) == 0) {
                            ov9Var.S = i + 1;
                            ov9Var.R = 0;
                            rv9Var.b("torch result not applied; rebuilding request: enabled=" + ov9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            ov9Var.a();
                        } else if (i2 >= 6) {
                            rv9Var.b("torch result failed: enabled=" + ov9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + ov9Var.S);
                            ov9Var.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= ov9Var.a1) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (ov9Var.Z0 == 0) {
                ov9Var.Z0 = l.longValue();
                ov9Var.b1 = 1L;
            } else {
                long longValue = l.longValue() - ov9Var.a1;
                ov9Var.d1++;
                ov9Var.e1 += longValue;
                double d = longValue;
                ov9Var.f1 = (d * d) + ov9Var.f1;
                long j = ov9Var.g1;
                if (j == 0 || longValue < j) {
                    ov9Var.g1 = longValue;
                }
                ov9Var.h1 = Math.max(ov9Var.h1, longValue);
                if (longValue > 50000000) {
                    ov9Var.i1++;
                }
                if (longValue > 100000000) {
                    ov9Var.j1++;
                }
                ov9Var.b1++;
            }
            long j2 = ov9Var.c1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                ov9Var.k1++;
                ov9Var.l1 += j3;
                ov9Var.m1 = Math.max(ov9Var.m1, j3);
            }
            ov9Var.c1 = elapsedRealtimeNanos;
            ov9Var.a1 = l.longValue();
            long longValue2 = l.longValue() - ov9Var.Z0;
            if (longValue2 >= 3000000000L) {
                float f = ((ov9Var.b1 - 1) * 1.0E9f) / longValue2;
                kx9 kx9Var = ov9Var.I;
                byte b = kx9Var == null ? (byte) 0 : kx9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) ov9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(ov9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(ov9.d(ov9Var.e1, ov9Var.d1));
                sb.append(", min=");
                sb.append(ov9Var.g1 / 1000000.0f);
                sb.append(", max=");
                sb.append(ov9Var.h1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(ov9.Y(ov9Var.f1, ov9Var.e1, ov9Var.d1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(ov9Var.i1);
                sb.append(", over100ms=");
                sb.append(ov9Var.j1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(ov9.d(ov9Var.l1, ov9Var.k1));
                sb.append(", max=");
                sb.append(ov9Var.m1 / 1000000.0f);
                sb.append("}");
                rv9Var.b(sb.toString());
                ov9Var.S();
                ov9Var.Z0 = l.longValue();
                ov9Var.a1 = l.longValue();
                ov9Var.b1 = 1L;
                ov9Var.c1 = elapsedRealtimeNanos;
            }
        }
    }
}
