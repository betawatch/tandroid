// default package

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class k3a extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ o3a a;

    public k3a(o3a o3aVar) {
        this.a = o3aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        int i;
        o3a o3aVar = this.a;
        r3a r3aVar = o3aVar.j;
        if (cameraCaptureSession == o3aVar.z) {
            if (o3aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == o3aVar.U) {
                    o3aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    boolean z = !o3aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2);
                    boolean z2 = !o3aVar.O || num2 == null || num2.intValue() == 3 || num2.intValue() == 4;
                    if (z && z2) {
                        r3aVar.b("torch result confirmed: enabled=" + o3aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + o3aVar.R + ", retries=" + o3aVar.S);
                        o3aVar.Q = false;
                    } else {
                        int i2 = o3aVar.R;
                        if (i2 == 3 && (i = o3aVar.S) == 0) {
                            o3aVar.S = i + 1;
                            o3aVar.R = 0;
                            r3aVar.b("torch result not applied; rebuilding request: enabled=" + o3aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            o3aVar.a();
                        } else if (i2 >= 6) {
                            r3aVar.b("torch result failed: enabled=" + o3aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + o3aVar.S);
                            o3aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l == null || l.longValue() <= o3aVar.Z0) {
                return;
            }
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            if (o3aVar.Y0 == 0) {
                o3aVar.Y0 = l.longValue();
                o3aVar.a1 = 1L;
            } else {
                long longValue = l.longValue() - o3aVar.Z0;
                o3aVar.c1++;
                o3aVar.d1 += longValue;
                double d = longValue;
                o3aVar.e1 = (d * d) + o3aVar.e1;
                long j = o3aVar.f1;
                if (j == 0 || longValue < j) {
                    o3aVar.f1 = longValue;
                }
                o3aVar.g1 = Math.max(o3aVar.g1, longValue);
                if (longValue > 50000000) {
                    o3aVar.h1++;
                }
                if (longValue > 100000000) {
                    o3aVar.i1++;
                }
                o3aVar.a1++;
            }
            long j2 = o3aVar.b1;
            if (j2 != 0) {
                long j3 = elapsedRealtimeNanos - j2;
                o3aVar.j1++;
                o3aVar.k1 += j3;
                o3aVar.l1 = Math.max(o3aVar.l1, j3);
            }
            o3aVar.b1 = elapsedRealtimeNanos;
            o3aVar.Z0 = l.longValue();
            long longValue2 = l.longValue() - o3aVar.Y0;
            if (longValue2 >= 3000000000L) {
                float f = ((o3aVar.a1 - 1) * 1.0E9f) / longValue2;
                m5a m5aVar = o3aVar.I;
                byte b = m5aVar == null ? (byte) 0 : m5aVar.a;
                StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                sb.append(f);
                sb.append(", requestedFps=");
                sb.append((int) o3aVar.h.a);
                sb.append(", activeFps=");
                sb.append(b == 0 ? "unknown" : Integer.valueOf(b));
                sb.append(", targetMet=");
                sb.append(b == 0 || f >= ((float) b) * 0.85f);
                sb.append(", fpsRange=");
                sb.append(o3aVar.J);
                sb.append(", sensorIntervalMs={avg=");
                sb.append(o3a.d(o3aVar.d1, o3aVar.c1));
                sb.append(", min=");
                sb.append(o3aVar.f1 / 1000000.0f);
                sb.append(", max=");
                sb.append(o3aVar.g1 / 1000000.0f);
                sb.append(", jitter=");
                sb.append(o3a.W(o3aVar.e1, o3aVar.d1, o3aVar.c1));
                sb.append("}, sensorGaps={over50ms=");
                sb.append(o3aVar.h1);
                sb.append(", over100ms=");
                sb.append(o3aVar.i1);
                sb.append("}, callbackIntervalMs={avg=");
                sb.append(o3a.d(o3aVar.k1, o3aVar.j1));
                sb.append(", max=");
                sb.append(o3aVar.l1 / 1000000.0f);
                sb.append("}");
                r3aVar.b(sb.toString());
                o3aVar.Q();
                o3aVar.Y0 = l.longValue();
                o3aVar.Z0 = l.longValue();
                o3aVar.a1 = 1L;
                o3aVar.b1 = elapsedRealtimeNanos;
            }
        }
    }
}
