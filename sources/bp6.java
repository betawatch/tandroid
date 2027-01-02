// default package

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaController b;

    public /* synthetic */ bp6(MediaController mediaController, byte b) {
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
                    mediaController.t0 = rd7.g1().getFloat("playbackSpeed", 1.0f);
                    mediaController.u0 = rd7.g1().getFloat("musicPlaybackSpeed", 1.0f);
                    mediaController.v0 = rd7.g1().getFloat("fastPlaybackSpeed", 1.8f);
                    mediaController.w0 = rd7.g1().getFloat("fastMusicPlaybackSpeed", 1.8f);
                    SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
                    mediaController.c = sensorManager;
                    mediaController.h = sensorManager.getDefaultSensor(10);
                    Sensor defaultSensor = mediaController.c.getDefaultSensor(9);
                    mediaController.n = defaultSensor;
                    if (mediaController.h == null || defaultSensor == null) {
                        if (i21.a) {
                            xc4.b("gravity or linear sensor not found");
                        }
                        mediaController.f = mediaController.c.getDefaultSensor(1);
                        mediaController.h = null;
                        mediaController.n = null;
                    }
                    mediaController.e = mediaController.c.getDefaultSensor(8);
                    mediaController.d = ((PowerManager) a.b.getSystemService("power")).newWakeLock(32, "telegram:proximity_lock");
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                try {
                    jp6 jp6Var = new jp6(mediaController);
                    TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                    if (telephonyManager != null) {
                        telephonyManager.listen(jp6Var, 32);
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                for (int i = 0; i < 4; i++) {
                    jq7.f(i).a(mediaController, jq7.a2);
                    jq7.f(i).a(mediaController, jq7.T1);
                    jq7.f(i).a(mediaController, 1);
                    jq7.f(i).a(mediaController, 7);
                    jq7.f(i).a(mediaController, 44);
                    jq7.f(i).a(mediaController, 76);
                    jq7.f(i).a(mediaController, 35);
                    jq7.f(i).a(mediaController, jq7.a4);
                    jq7.e().a(mediaController, jq7.Q4);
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
