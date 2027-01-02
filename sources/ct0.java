// default package

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ct0 {
    public final SensorManager a;
    public Sensor b;
    public long c;
    public Sensor d;
    public long e;
    public Sensor f;
    public Sensor g;
    public long h;
    public Sensor i;
    public long j;
    public ow0 k;
    public boolean l;
    public lz m;
    public zs0 o;
    public zs0 q;
    public zs0 s;
    public final ys0 n = new ys0(this, (byte) 0);
    public final ys0 p = new ys0(this, (byte) 1);
    public final at0 r = new at0(this);
    public final bt0 t = new bt0(this);

    public ct0(Context context) {
        this.a = (SensorManager) context.getSystemService("sensor");
    }

    public static int a(long j) {
        if (j >= 160) {
            return 3;
        }
        return j >= 60 ? 2 : 1;
    }

    public final void b() {
        if (this.l) {
            return;
        }
        this.l = true;
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            Sensor sensor = this.b;
            if (sensor != null) {
                sensorManager.unregisterListener(this.n, sensor);
            }
            lz lzVar = this.m;
            if (lzVar != null) {
                pm.r(lzVar);
                this.m = null;
            }
            Sensor sensor2 = this.d;
            if (sensor2 != null) {
                sensorManager.unregisterListener(this.p, sensor2);
            }
            zs0 zs0Var = this.o;
            if (zs0Var != null) {
                pm.r(zs0Var);
                this.o = null;
            }
            Sensor sensor3 = this.g;
            at0 at0Var = this.r;
            if (sensor3 != null) {
                sensorManager.unregisterListener(at0Var, sensor3);
            }
            Sensor sensor4 = this.f;
            if (sensor4 != null) {
                sensorManager.unregisterListener(at0Var, sensor4);
            }
            zs0 zs0Var2 = this.q;
            if (zs0Var2 != null) {
                pm.r(zs0Var2);
                this.q = null;
            }
            Sensor sensor5 = this.i;
            if (sensor5 != null) {
                sensorManager.unregisterListener(this.t, sensor5);
            }
            zs0 zs0Var3 = this.s;
            if (zs0Var3 != null) {
                pm.r(zs0Var3);
                this.s = null;
            }
        }
    }

    public final boolean c(long j) {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        if (this.b == null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            this.b = defaultSensor;
            if (defaultSensor == null) {
                return false;
            }
            this.c = j;
            if (!this.l) {
                sensorManager.registerListener(this.n, defaultSensor, a(j));
            }
        }
        return true;
    }

    public final boolean d(long j) {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        if (this.d == null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(4);
            this.d = defaultSensor;
            if (defaultSensor == null) {
                return false;
            }
            this.e = j;
            if (!this.l) {
                sensorManager.registerListener(this.p, defaultSensor, a(j));
            }
        }
        return true;
    }

    public final boolean e(long j, boolean z) {
        Sensor sensor;
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        bt0 bt0Var = this.t;
        at0 at0Var = this.r;
        if (z) {
            if (this.i != null) {
                zs0 zs0Var = this.s;
                if (zs0Var != null) {
                    pm.r(zs0Var);
                    this.s = null;
                }
                if (!this.l && (sensor = this.i) != null) {
                    sensorManager.unregisterListener(bt0Var, sensor);
                }
                this.i = null;
            }
            if (this.f == null || this.g == null) {
                this.g = sensorManager.getDefaultSensor(1);
                Sensor defaultSensor = sensorManager.getDefaultSensor(2);
                this.f = defaultSensor;
                Sensor sensor2 = this.g;
                if (sensor2 == null || defaultSensor == null) {
                    return false;
                }
                this.h = j;
                if (!this.l) {
                    sensorManager.registerListener(at0Var, sensor2, a(j));
                    sensorManager.registerListener(at0Var, this.f, a(j));
                    return true;
                }
            }
        } else {
            if (this.f != null || this.g != null) {
                zs0 zs0Var2 = this.q;
                if (zs0Var2 != null) {
                    pm.r(zs0Var2);
                    this.q = null;
                }
                if (!this.l) {
                    Sensor sensor3 = this.g;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(at0Var, sensor3);
                    }
                    Sensor sensor4 = this.f;
                    if (sensor4 != null) {
                        sensorManager.unregisterListener(at0Var, sensor4);
                    }
                }
                this.g = null;
                this.f = null;
            }
            if (this.i == null) {
                Sensor defaultSensor2 = sensorManager.getDefaultSensor(15);
                this.i = defaultSensor2;
                if (defaultSensor2 == null) {
                    return false;
                }
                this.j = j;
                if (!this.l) {
                    sensorManager.registerListener(bt0Var, defaultSensor2, a(j));
                }
            }
        }
        return true;
    }

    public final boolean f() {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        Sensor sensor = this.b;
        if (sensor == null) {
            return true;
        }
        if (!this.l) {
            sensorManager.unregisterListener(this.n, sensor);
        }
        lz lzVar = this.m;
        if (lzVar != null) {
            pm.r(lzVar);
            this.m = null;
        }
        this.b = null;
        return true;
    }

    public final boolean g() {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        Sensor sensor = this.d;
        if (sensor == null) {
            return true;
        }
        if (!this.l) {
            sensorManager.unregisterListener(this.p, sensor);
        }
        zs0 zs0Var = this.o;
        if (zs0Var != null) {
            pm.r(zs0Var);
            this.o = null;
        }
        this.d = null;
        return true;
    }

    public final boolean h() {
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            return false;
        }
        Sensor sensor = this.g;
        if (sensor == null && this.f == null && this.i == null) {
            return true;
        }
        if (!this.l) {
            at0 at0Var = this.r;
            if (sensor != null) {
                sensorManager.unregisterListener(at0Var, sensor);
            }
            Sensor sensor2 = this.f;
            if (sensor2 != null) {
                sensorManager.unregisterListener(at0Var, sensor2);
            }
            Sensor sensor3 = this.i;
            if (sensor3 != null) {
                sensorManager.unregisterListener(this.t, sensor3);
            }
        }
        zs0 zs0Var = this.q;
        if (zs0Var != null) {
            pm.r(zs0Var);
            this.q = null;
        }
        zs0 zs0Var2 = this.s;
        if (zs0Var2 != null) {
            pm.r(zs0Var2);
            this.s = null;
        }
        this.g = null;
        this.f = null;
        this.i = null;
        return true;
    }
}
