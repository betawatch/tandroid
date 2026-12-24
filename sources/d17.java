// default package

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class d17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaController b;

    public /* synthetic */ d17(MediaController mediaController, byte b) {
        this.a = b;
        this.b = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MediaController mediaController = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    mediaController.t0 = pq7.f1().getFloat("playbackSpeed", 1.0f);
                    mediaController.u0 = pq7.f1().getFloat("musicPlaybackSpeed", 1.0f);
                    mediaController.v0 = pq7.f1().getFloat("fastPlaybackSpeed", 1.8f);
                    mediaController.w0 = pq7.f1().getFloat("fastMusicPlaybackSpeed", 1.8f);
                    SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
                    mediaController.c = sensorManager;
                    mediaController.h = sensorManager.getDefaultSensor(10);
                    Sensor defaultSensor = mediaController.c.getDefaultSensor(9);
                    mediaController.n = defaultSensor;
                    if (mediaController.h == null || defaultSensor == null) {
                        if (g41.a) {
                            tk4.b("gravity or linear sensor not found");
                        }
                        mediaController.f = mediaController.c.getDefaultSensor(1);
                        mediaController.h = null;
                        mediaController.n = null;
                    }
                    mediaController.e = mediaController.c.getDefaultSensor(8);
                    mediaController.d = ((PowerManager) a.b.getSystemService("power")).newWakeLock(32, "telegram:proximity_lock");
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                try {
                    n17 n17Var = new n17(mediaController);
                    TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                    if (telephonyManager != null) {
                        telephonyManager.listen(n17Var, 32);
                        break;
                    }
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                for (int i = 0; i < 4; i++) {
                    j38.f(i).a(mediaController, j38.a2);
                    j38.f(i).a(mediaController, j38.T1);
                    j38.f(i).a(mediaController, 1);
                    j38.f(i).a(mediaController, 7);
                    j38.f(i).a(mediaController, 44);
                    j38.f(i).a(mediaController, 76);
                    j38.f(i).a(mediaController, 35);
                    j38.f(i).a(mediaController, j38.a4);
                    j38.e().a(mediaController, j38.Q4);
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                Sensor sensor = mediaController.h;
                if (sensor != null) {
                    mediaController.c.unregisterListener(mediaController, sensor);
                }
                Sensor sensor2 = mediaController.n;
                if (sensor2 != null) {
                    mediaController.c.unregisterListener(mediaController, sensor2);
                }
                Sensor sensor3 = mediaController.f;
                if (sensor3 != null) {
                    mediaController.c.unregisterListener(mediaController, sensor3);
                }
                mediaController.c.unregisterListener(mediaController, mediaController.e);
                break;
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                Sensor sensor4 = mediaController.n;
                if (sensor4 != null) {
                    mediaController.c.registerListener(mediaController, sensor4, 30000);
                }
                Sensor sensor5 = mediaController.h;
                if (sensor5 != null) {
                    mediaController.c.registerListener(mediaController, sensor5, 30000);
                }
                Sensor sensor6 = mediaController.f;
                if (sensor6 != null) {
                    mediaController.c.registerListener(mediaController, sensor6, 30000);
                }
                mediaController.c.registerListener(mediaController, mediaController.e, 3);
                break;
        }
    }
}
