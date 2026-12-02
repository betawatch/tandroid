// default package

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioRecord;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class br6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaController b;

    public /* synthetic */ br6(MediaController mediaController, byte b) {
        this.a = b;
        this.b = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        MediaController mediaController = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    mediaController.B1 = (char) 48000;
                    int minBufferSize = AudioRecord.getMinBufferSize(48000, 16, 2);
                    if (minBufferSize <= 0) {
                        minBufferSize = 1280;
                    }
                    mediaController.A1 = minBufferSize;
                    while (i < 5) {
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(mediaController.A1);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        mediaController.y1.add(allocateDirect);
                        i++;
                    }
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    mediaController.q0 = zg7.e1().getFloat("playbackSpeed", 1.0f);
                    mediaController.r0 = zg7.e1().getFloat("musicPlaybackSpeed", 1.0f);
                    mediaController.s0 = zg7.e1().getFloat("fastPlaybackSpeed", 1.8f);
                    mediaController.t0 = zg7.e1().getFloat("fastMusicPlaybackSpeed", 1.8f);
                    SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
                    mediaController.c = sensorManager;
                    mediaController.h = sensorManager.getDefaultSensor(10);
                    Sensor defaultSensor = mediaController.c.getDefaultSensor(9);
                    mediaController.n = defaultSensor;
                    if (mediaController.h == null || defaultSensor == null) {
                        if (d21.a) {
                            ve4.b("gravity or linear sensor not found");
                        }
                        mediaController.f = mediaController.c.getDefaultSensor(1);
                        mediaController.h = null;
                        mediaController.n = null;
                    }
                    mediaController.e = mediaController.c.getDefaultSensor(8);
                    mediaController.d = ((PowerManager) a.b.getSystemService("power")).newWakeLock(32, "telegram:proximity_lock");
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                try {
                    yr6 yr6Var = new yr6(mediaController);
                    TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                    if (telephonyManager != null) {
                        telephonyManager.listen(yr6Var, 32);
                        break;
                    }
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                while (i < 4) {
                    es7.f(i).a(mediaController, es7.Y1);
                    es7.f(i).a(mediaController, es7.R1);
                    es7.f(i).a(mediaController, 1);
                    es7.f(i).a(mediaController, 7);
                    es7.f(i).a(mediaController, 42);
                    es7.f(i).a(mediaController, 74);
                    es7.f(i).a(mediaController, 33);
                    es7.f(i).a(mediaController, es7.V3);
                    es7.e().a(mediaController, es7.K4);
                    i++;
                }
                break;
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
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
            case 4:
                ConcurrentHashMap concurrentHashMap5 = MediaController.W1;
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
            case 5:
                ConcurrentHashMap concurrentHashMap6 = MediaController.W1;
                mediaController.P();
                break;
            case 6:
                ConcurrentHashMap concurrentHashMap7 = MediaController.W1;
                mediaController.M1 = null;
                es7.f(mediaController.i1).k(es7.m2, Integer.valueOf(mediaController.h1));
                break;
            default:
                ConcurrentHashMap concurrentHashMap8 = MediaController.W1;
                mediaController.a0(true);
                mediaController.f1 = new AudioRecord(0, mediaController.B1, 16, 2, mediaController.A1);
                System.currentTimeMillis();
                mediaController.m1 = 0;
                mediaController.w1 = 0L;
                mediaController.z1.rewind();
                mediaController.f1.startRecording();
                mediaController.N1.c(mediaController.P1);
                es7.f(mediaController.i1).k(es7.p2, new Object[0]);
                break;
        }
    }
}
