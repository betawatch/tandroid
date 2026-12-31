// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fr9 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ jr9 a;

    public fr9(jr9 jr9Var) {
        this.a = jr9Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        jr9 jr9Var = this.a;
        mr9 mr9Var = jr9Var.j;
        if (cameraCaptureSession == jr9Var.z) {
            if (jr9Var.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == jr9Var.U) {
                    jr9Var.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !jr9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !jr9Var.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        mr9Var.b("torch result confirmed: enabled=" + jr9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + jr9Var.R + ", retries=" + jr9Var.S);
                        jr9Var.Q = false;
                    } else {
                        int i2 = jr9Var.R;
                        if (i2 == 3 && (i = jr9Var.S) == 0) {
                            jr9Var.S = i + 1;
                            jr9Var.R = 0;
                            mr9Var.b("torch result not applied; rebuilding request: enabled=" + jr9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            jr9Var.a();
                        } else if (i2 >= 6) {
                            mr9Var.b("torch result failed: enabled=" + jr9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + jr9Var.S);
                            jr9Var.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= jr9Var.a1) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (jr9Var.Z0 == 0) {
                jr9Var.Z0 = l.longValue();
                jr9Var.b1 = 1L;
            } else {
                long longValue = l.longValue() - jr9Var.a1;
                jr9Var.d1++;
                jr9Var.e1 += longValue;
                double d = longValue;
                jr9Var.f1 = (d * d) + jr9Var.f1;
                long j = jr9Var.g1;
                if (j == 0 || longValue < j) {
                    jr9Var.g1 = longValue;
                }
                jr9Var.h1 = Math.max(jr9Var.h1, longValue);
                if (longValue > 50000000) {
                    jr9Var.i1++;
                }
                if (longValue > 100000000) {
                    jr9Var.j1++;
                }
                jr9Var.b1++;
            }
            long j2 = jr9Var.c1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                jr9Var.k1++;
                jr9Var.l1 += j3;
                jr9Var.m1 = Math.max(jr9Var.m1, j3);
            }
            jr9Var.c1 = elapsedRealtimeNanos;
            jr9Var.a1 = l.longValue();
            long longValue2 = l.longValue() - jr9Var.Z0;
            if (longValue2 >= 3000000000L) {
                float f = ((jr9Var.b1 - 1) * 1.0E9f) / longValue2;
                gt9 gt9Var = jr9Var.I;
                byte b = gt9Var == null ? (byte) 0 : gt9Var.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) jr9Var.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(jr9Var.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(jr9.d(jr9Var.e1, jr9Var.d1));
                sb.append(", min=");
                sb.append(jr9Var.g1 / 1000000.0f);
                sb.append(", max=");
                sb.append(jr9Var.h1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(jr9.Y(jr9Var.f1, jr9Var.e1, jr9Var.d1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(jr9Var.i1);
                sb.append(", over100ms=");
                sb.append(jr9Var.j1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(jr9.d(jr9Var.l1, jr9Var.k1));
                sb.append(", max=");
                sb.append(jr9Var.m1 / 1000000.0f);
                sb.append("}");
                mr9Var.b(sb.toString());
                jr9Var.S();
                jr9Var.Z0 = l.longValue();
                jr9Var.a1 = l.longValue();
                jr9Var.b1 = 1L;
                jr9Var.c1 = elapsedRealtimeNanos;
            }
        }
    }
}
