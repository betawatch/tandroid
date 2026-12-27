// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class t3a extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ x3a a;

    public t3a(x3a x3aVar) {
        this.a = x3aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        x3a x3aVar = this.a;
        a4a a4aVar = x3aVar.j;
        if (cameraCaptureSession == x3aVar.z) {
            if (x3aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == x3aVar.U) {
                    x3aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !x3aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !x3aVar.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        a4aVar.b("torch result confirmed: enabled=" + x3aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + x3aVar.R + ", retries=" + x3aVar.S);
                        x3aVar.Q = false;
                    } else {
                        int i2 = x3aVar.R;
                        if (i2 == 3 && (i = x3aVar.S) == 0) {
                            x3aVar.S = i + 1;
                            x3aVar.R = 0;
                            a4aVar.b("torch result not applied; rebuilding request: enabled=" + x3aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            x3aVar.a();
                        } else if (i2 >= 6) {
                            a4aVar.b("torch result failed: enabled=" + x3aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + x3aVar.S);
                            x3aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= x3aVar.a1) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (x3aVar.Z0 == 0) {
                x3aVar.Z0 = l.longValue();
                x3aVar.b1 = 1L;
            } else {
                long longValue = l.longValue() - x3aVar.a1;
                x3aVar.d1++;
                x3aVar.e1 += longValue;
                double d = longValue;
                x3aVar.f1 = (d * d) + x3aVar.f1;
                long j = x3aVar.g1;
                if (j == 0 || longValue < j) {
                    x3aVar.g1 = longValue;
                }
                x3aVar.h1 = Math.max(x3aVar.h1, longValue);
                if (longValue > 50000000) {
                    x3aVar.i1++;
                }
                if (longValue > 100000000) {
                    x3aVar.j1++;
                }
                x3aVar.b1++;
            }
            long j2 = x3aVar.c1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                x3aVar.k1++;
                x3aVar.l1 += j3;
                x3aVar.m1 = Math.max(x3aVar.m1, j3);
            }
            x3aVar.c1 = elapsedRealtimeNanos;
            x3aVar.a1 = l.longValue();
            long longValue2 = l.longValue() - x3aVar.Z0;
            if (longValue2 >= 3000000000L) {
                float f = ((x3aVar.b1 - 1) * 1.0E9f) / longValue2;
                t5a t5aVar = x3aVar.I;
                byte b = t5aVar == null ? (byte) 0 : t5aVar.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) x3aVar.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(x3aVar.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(x3a.d(x3aVar.e1, x3aVar.d1));
                sb.append(", min=");
                sb.append(x3aVar.g1 / 1000000.0f);
                sb.append(", max=");
                sb.append(x3aVar.h1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(x3a.Y(x3aVar.f1, x3aVar.e1, x3aVar.d1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(x3aVar.i1);
                sb.append(", over100ms=");
                sb.append(x3aVar.j1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(x3a.d(x3aVar.l1, x3aVar.k1));
                sb.append(", max=");
                sb.append(x3aVar.m1 / 1000000.0f);
                sb.append("}");
                a4aVar.b(sb.toString());
                x3aVar.S();
                x3aVar.Z0 = l.longValue();
                x3aVar.a1 = l.longValue();
                x3aVar.b1 = 1L;
                x3aVar.c1 = elapsedRealtimeNanos;
            }
        }
    }
}
