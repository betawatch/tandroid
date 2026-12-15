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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ax7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx7 b;

    public /* synthetic */ ax7(mx7 mx7Var, byte b) {
        this.a = b;
        this.b = mx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        final byte b2 = 1;
        mx7 mx7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = mx7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    long B0 = xa7.B0(xa7Var.k);
                    TLRPC.Message message = xa7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !ri3.B(B0) && (xa7Var.k.peer_id.channel_id == 0 || xa7Var.B4())) {
                        arrayList2.add(0, xa7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !bm.q2(false) && !doa.B) {
                    bm.f3(new cx7(mx7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    mx7Var.R();
                    break;
                } else {
                    mx7.m0.b(mx7Var.e0, null);
                    mx7Var.Z(true);
                    break;
                }
                break;
            case 2:
                mx7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - mx7Var.X) > 100) {
                        mx7Var.X = SystemClock.elapsedRealtime();
                        if (mx7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            mx7Var.Y = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: ix7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    zf4.g(e, true);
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
                                                    zf4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = mx7Var.a0;
                        if (i3 == 0 && !mx7Var.c0) {
                            mx7Var.c0 = true;
                            i3 = mx7Var.Y.load(a.b, R.raw.sound_out, 1);
                            mx7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                mx7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                zf4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
                break;
            case 4:
                mx7Var.Z(false);
                break;
            case 5:
                mx7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (mx7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            mx7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: ix7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    zf4.g(e3, true);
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
                                                    zf4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = mx7Var.Z;
                        if (i5 == 0 && !mx7Var.b0) {
                            mx7Var.b0 = true;
                            i5 = mx7Var.Y.load(a.b, R.raw.sound_in, 1);
                            mx7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                mx7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                ro6 ro6Var = mx7Var.c;
                ArrayList arrayList3 = mx7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    xa7 xa7Var2 = (xa7) arrayList3.get(i7);
                    if (xa7Var2 != null && xa7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) ro6Var.f(xa7.B0(xa7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(xa7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                ro6Var.l(xa7.B0(xa7Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                wl7 messagesStorage = mx7Var.getMessagesStorage();
                messagesStorage.a.b(new uj7(messagesStorage, (byte) 17));
                if (z4) {
                    mx7Var.Z(false);
                    break;
                }
                break;
            case 7:
                mx7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = mx7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                mx7Var.F.b();
                wl7 messagesStorage2 = mx7Var.getMessagesStorage();
                messagesStorage2.a.b(new uj7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    mx7Var.Z(false);
                    break;
                }
                break;
            case 9:
                ro6 ro6Var2 = mx7Var.h;
                mx7.m0.b(mx7Var.e0, null);
                mx7Var.n.b();
                for (int i8 = 0; i8 < ro6Var2.m(); i8++) {
                    mx7.m0.b(((Integer) ro6Var2.n(i8)).intValue(), null);
                }
                ro6Var2.b();
                break;
            case 10:
                mx7Var.S(mx7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = mx7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    lx7 lx7Var = (lx7) arrayList5.get(i9);
                    Iterator it = lx7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (lx7Var.c.isEmpty()) {
                            wl7 messagesStorage3 = mx7Var.getMessagesStorage();
                            messagesStorage3.a.b(new xk7(messagesStorage3, lx7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            wl7 messagesStorage4 = mx7Var.getMessagesStorage();
                            messagesStorage4.a.b(new cl7(messagesStorage4, lx7Var, b2));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    mx7Var.Z(false);
                }
                mx7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = mx7Var.W;
                ArrayList arrayList6 = mx7Var.b;
                if (o21.a) {
                    zf4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    mx7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    zf4.g(e5, true);
                    return;
                }
                break;
            default:
                mx7Var.getNotificationCenter().a(mx7Var, ov7.a2);
                break;
        }
    }
}
