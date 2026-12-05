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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;

    public /* synthetic */ dv7(qv7 qv7Var, byte b) {
        this.a = b;
        this.b = qv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = qv7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    e97 e97Var = (e97) arrayList.get(i);
                    long B0 = e97.B0(e97Var.k);
                    TLRPC.Message message = e97Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !uh3.B(B0) && (e97Var.k.peer_id.channel_id == 0 || e97Var.A4())) {
                        arrayList2.add(0, e97Var);
                    }
                }
                if (!arrayList2.isEmpty() && !pl.p2(false) && !tla.A) {
                    pl.e3(new fv7(qv7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    qv7Var.R();
                    break;
                } else {
                    qv7.m0.b(qv7Var.e0, null);
                    qv7Var.Z(true);
                    break;
                }
                break;
            case 2:
                qv7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - qv7Var.X) > 100) {
                        qv7Var.X = SystemClock.elapsedRealtime();
                        if (qv7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            qv7Var.Y = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: mv7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    ef4.g(e, true);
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
                                                    ef4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = qv7Var.a0;
                        if (i3 == 0 && !qv7Var.c0) {
                            qv7Var.c0 = true;
                            i3 = qv7Var.Y.load(a.b, R.raw.sound_out, 1);
                            qv7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                qv7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                ef4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
                break;
            case 4:
                qv7Var.Z(false);
                break;
            case 5:
                qv7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (qv7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            qv7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: mv7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    ef4.g(e3, true);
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
                                                    ef4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = qv7Var.Z;
                        if (i5 == 0 && !qv7Var.b0) {
                            qv7Var.b0 = true;
                            i5 = qv7Var.Y.load(a.b, R.raw.sound_in, 1);
                            qv7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                qv7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                ef4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        ef4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                lm6 lm6Var = qv7Var.c;
                ArrayList arrayList3 = qv7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    e97 e97Var2 = (e97) arrayList3.get(i7);
                    if (e97Var2 != null && e97Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) lm6Var.f(e97.B0(e97Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(e97Var2.f1());
                            if (sparseArray.size() <= 0) {
                                lm6Var.l(e97.B0(e97Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                ak7 messagesStorage = qv7Var.getMessagesStorage();
                messagesStorage.a.b(new xh7(messagesStorage, (byte) 17));
                if (z4) {
                    qv7Var.Z(false);
                    break;
                }
                break;
            case 7:
                qv7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = qv7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                qv7Var.F.b();
                ak7 messagesStorage2 = qv7Var.getMessagesStorage();
                messagesStorage2.a.b(new xh7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    qv7Var.Z(false);
                    break;
                }
                break;
            case 9:
                lm6 lm6Var2 = qv7Var.h;
                qv7.m0.b(qv7Var.e0, null);
                qv7Var.n.b();
                for (int i8 = 0; i8 < lm6Var2.m(); i8++) {
                    qv7.m0.b(((Integer) lm6Var2.n(i8)).intValue(), null);
                }
                lm6Var2.b();
                break;
            case 10:
                qv7Var.S(qv7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = qv7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    pv7 pv7Var = (pv7) arrayList5.get(i9);
                    Iterator it = pv7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (pv7Var.c.isEmpty()) {
                            ak7 messagesStorage3 = qv7Var.getMessagesStorage();
                            messagesStorage3.a.b(new bj7(messagesStorage3, pv7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            ak7 messagesStorage4 = qv7Var.getMessagesStorage();
                            messagesStorage4.a.b(new fd7(messagesStorage4, pv7Var, (byte) 29));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    qv7Var.Z(false);
                }
                qv7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = qv7Var.W;
                ArrayList arrayList6 = qv7Var.b;
                if (e21.a) {
                    ef4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    qv7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    ef4.g(e5, true);
                    return;
                }
                break;
            default:
                qv7Var.getNotificationCenter().a(qv7Var, rt7.a2);
                break;
        }
    }
}
