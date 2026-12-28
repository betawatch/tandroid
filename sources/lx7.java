// default package

import android.media.SoundPool;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class lx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx7 b;

    public /* synthetic */ lx7(xx7 xx7Var, byte b) {
        this.a = b;
        this.b = xx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        xx7 xx7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xx7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    long E0 = xa7.E0(xa7Var.k);
                    TLRPC.Message message = xa7Var.k;
                    if ((!message.mentioned || !(message.action instanceof pdc)) && !fj3.B(E0) && (xa7Var.k.peer_id.channel_id == 0 || xa7Var.M4())) {
                        arrayList2.add(0, xa7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !nm.r2(false) && !fna.A) {
                    nm.h3(new nx7(xx7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    xx7Var.R();
                    break;
                } else {
                    xx7.p0.b(xx7Var.h0, null);
                    xx7Var.Z(true);
                    break;
                }
                break;
            case 2:
                xx7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - xx7Var.a0) > 100) {
                        xx7Var.a0 = SystemClock.elapsedRealtime();
                        if (xx7Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            xx7Var.b0 = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: tx7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    tg4.g(e, true);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e2) {
                                                    tg4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = xx7Var.d0;
                        if (i3 == 0 && !xx7Var.f0) {
                            xx7Var.f0 = true;
                            i3 = xx7Var.b0.load(a.b, R.raw.sound_out, 1);
                            xx7Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                xx7Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                tg4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
                break;
            case 4:
                xx7Var.Z(false);
                break;
            case 5:
                xx7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (xx7Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            xx7Var.b0 = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: tx7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    tg4.g(e3, true);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e22) {
                                                    tg4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = xx7Var.c0;
                        if (i5 == 0 && !xx7Var.e0) {
                            xx7Var.e0 = true;
                            i5 = xx7Var.b0.load(a.b, R.raw.sound_in, 1);
                            xx7Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                xx7Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                xo6 xo6Var = xx7Var.c;
                ArrayList arrayList3 = xx7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    xa7 xa7Var2 = (xa7) arrayList3.get(i7);
                    if (xa7Var2 != null && xa7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(xa7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(xa7Var2.j1());
                            if (sparseArray.size() <= 0) {
                                xo6Var.l(xa7.E0(xa7Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                xl7 messagesStorage = xx7Var.getMessagesStorage();
                messagesStorage.a.b(new lj7(messagesStorage, (byte) 18));
                if (z4) {
                    xx7Var.Z(false);
                    break;
                }
                break;
            case 7:
                xx7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = xx7Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                xx7Var.I.b();
                xl7 messagesStorage2 = xx7Var.getMessagesStorage();
                messagesStorage2.a.b(new lj7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    xx7Var.Z(false);
                    break;
                }
                break;
            case 9:
                xo6 xo6Var2 = xx7Var.h;
                xx7.p0.b(xx7Var.h0, null);
                xx7Var.n.b();
                for (int i8 = 0; i8 < xo6Var2.m(); i8++) {
                    xx7.p0.b(((Integer) xo6Var2.n(i8)).intValue(), null);
                }
                xo6Var2.b();
                break;
            case 10:
                xx7Var.S(xx7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = xx7Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    wx7 wx7Var = (wx7) arrayList5.get(i9);
                    Iterator it = wx7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (wx7Var.c.isEmpty()) {
                            xl7 messagesStorage3 = xx7Var.getMessagesStorage();
                            messagesStorage3.a.b(new wk7(messagesStorage3, wx7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            xl7 messagesStorage4 = xx7Var.getMessagesStorage();
                            messagesStorage4.a.b(new yj7(messagesStorage4, wx7Var, (byte) 12));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    xx7Var.Z(false);
                }
                xx7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = xx7Var.Z;
                ArrayList arrayList6 = xx7Var.b;
                if (y21.a) {
                    tg4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    xx7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    tg4.g(e5, true);
                    return;
                }
                break;
            default:
                xx7Var.getNotificationCenter().a(xx7Var, yv7.a2);
                break;
        }
    }
}
