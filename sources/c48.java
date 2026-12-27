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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class c48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o48 b;

    public /* synthetic */ c48(o48 o48Var, byte b) {
        this.a = b;
        this.b = o48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        final byte b2 = 1;
        o48 o48Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = o48Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    hh7 hh7Var = (hh7) arrayList.get(i);
                    long E0 = hh7.E0(hh7Var.k);
                    TLRPC.Message message = hh7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !cm3.B(E0) && (hh7Var.k.peer_id.channel_id == 0 || hh7Var.L4())) {
                        arrayList2.add(0, hh7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !an.r2(false) && !pwa.A) {
                    an.h3(new e48(o48Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    o48Var.R();
                    break;
                } else {
                    o48.p0.b(o48Var.h0, null);
                    o48Var.Z(true);
                    break;
                }
                break;
            case 2:
                o48Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - o48Var.a0) > 100) {
                        o48Var.a0 = SystemClock.elapsedRealtime();
                        if (o48Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            o48Var.b0 = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: k48
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    lk4.g(e, true);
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
                                                    lk4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = o48Var.d0;
                        if (i3 == 0 && !o48Var.f0) {
                            o48Var.f0 = true;
                            i3 = o48Var.b0.load(a.b, R.raw.sound_out, 1);
                            o48Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                o48Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                lk4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
                break;
            case 4:
                o48Var.Z(false);
                break;
            case 5:
                o48Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (o48Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            o48Var.b0 = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: k48
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    lk4.g(e3, true);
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
                                                    lk4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = o48Var.c0;
                        if (i5 == 0 && !o48Var.e0) {
                            o48Var.e0 = true;
                            i5 = o48Var.b0.load(a.b, R.raw.sound_in, 1);
                            o48Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                o48Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        lk4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                dv6 dv6Var = o48Var.c;
                ArrayList arrayList3 = o48Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    hh7 hh7Var2 = (hh7) arrayList3.get(i7);
                    if (hh7Var2 != null && hh7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) dv6Var.f(hh7.E0(hh7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(hh7Var2.i1());
                            if (sparseArray.size() <= 0) {
                                dv6Var.l(hh7.E0(hh7Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                ms7 messagesStorage = o48Var.getMessagesStorage();
                messagesStorage.a.b(new iq7(messagesStorage, (byte) 18));
                if (z4) {
                    o48Var.Z(false);
                    break;
                }
                break;
            case 7:
                o48Var.A();
                break;
            case 8:
                ArrayList arrayList4 = o48Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                o48Var.I.b();
                ms7 messagesStorage2 = o48Var.getMessagesStorage();
                messagesStorage2.a.b(new iq7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    o48Var.Z(false);
                    break;
                }
                break;
            case 9:
                dv6 dv6Var2 = o48Var.h;
                o48.p0.b(o48Var.h0, null);
                o48Var.n.b();
                for (int i8 = 0; i8 < dv6Var2.m(); i8++) {
                    o48.p0.b(((Integer) dv6Var2.n(i8)).intValue(), null);
                }
                dv6Var2.b();
                break;
            case 10:
                o48Var.S(o48Var.t());
                break;
            case 11:
                ArrayList arrayList5 = o48Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    n48 n48Var = (n48) arrayList5.get(i9);
                    Iterator it = n48Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (n48Var.c.isEmpty()) {
                            ms7 messagesStorage3 = o48Var.getMessagesStorage();
                            messagesStorage3.a.b(new nr7(messagesStorage3, n48Var.a, b2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            ms7 messagesStorage4 = o48Var.getMessagesStorage();
                            messagesStorage4.a.b(new qq7(messagesStorage4, n48Var, (byte) 12));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    o48Var.Z(false);
                }
                o48Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = o48Var.Z;
                ArrayList arrayList6 = o48Var.b;
                if (z31.a) {
                    lk4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    o48Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    lk4.g(e5, true);
                    return;
                }
                break;
            default:
                o48Var.getNotificationCenter().a(o48Var, q28.a2);
                break;
        }
    }
}
