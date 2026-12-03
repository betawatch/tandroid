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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class rt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;

    public /* synthetic */ rt7(eu7 eu7Var, byte b) {
        this.a = b;
        this.b = eu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = eu7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    s87 s87Var = (s87) arrayList.get(i);
                    long B0 = s87.B0(s87Var.k);
                    TLRPC.Message message = s87Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !uh3.B(B0) && (s87Var.k.peer_id.channel_id == 0 || s87Var.z4())) {
                        arrayList2.add(0, s87Var);
                    }
                }
                if (!arrayList2.isEmpty() && !ol.o2(false) && !lka.A) {
                    ol.d3(new tt7(eu7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    eu7Var.R();
                    break;
                } else {
                    eu7.m0.b(eu7Var.e0, null);
                    eu7Var.Z(true);
                    break;
                }
                break;
            case 2:
                eu7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - eu7Var.X) > 100) {
                        eu7Var.X = SystemClock.elapsedRealtime();
                        if (eu7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            eu7Var.Y = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: au7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    ue4.g(e, true);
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
                                                    ue4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = eu7Var.a0;
                        if (i3 == 0 && !eu7Var.c0) {
                            eu7Var.c0 = true;
                            i3 = eu7Var.Y.load(a.b, R.raw.sound_out, 1);
                            eu7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                eu7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                ue4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
                break;
            case 4:
                eu7Var.Z(false);
                break;
            case 5:
                eu7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (eu7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            eu7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: au7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    ue4.g(e3, true);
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
                                                    ue4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = eu7Var.Z;
                        if (i5 == 0 && !eu7Var.b0) {
                            eu7Var.b0 = true;
                            i5 = eu7Var.Y.load(a.b, R.raw.sound_in, 1);
                            eu7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                eu7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        ue4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                zl6 zl6Var = eu7Var.c;
                ArrayList arrayList3 = eu7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    s87 s87Var2 = (s87) arrayList3.get(i7);
                    if (s87Var2 != null && s87Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(s87Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(s87Var2.e1());
                            if (sparseArray.size() <= 0) {
                                zl6Var.l(s87.B0(s87Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                oj7 messagesStorage = eu7Var.getMessagesStorage();
                messagesStorage.a.c(new kh7(messagesStorage, (byte) 16));
                if (z4) {
                    eu7Var.Z(false);
                    break;
                }
                break;
            case 7:
                eu7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = eu7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                eu7Var.F.b();
                oj7 messagesStorage2 = eu7Var.getMessagesStorage();
                messagesStorage2.a.c(new kh7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    eu7Var.Z(false);
                    break;
                }
                break;
            case 9:
                zl6 zl6Var2 = eu7Var.h;
                eu7.m0.b(eu7Var.e0, null);
                eu7Var.n.b();
                for (int i8 = 0; i8 < zl6Var2.m(); i8++) {
                    eu7.m0.b(((Integer) zl6Var2.n(i8)).intValue(), null);
                }
                zl6Var2.b();
                break;
            case 10:
                eu7Var.S(eu7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = eu7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    du7 du7Var = (du7) arrayList5.get(i9);
                    Iterator it = du7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (du7Var.c.isEmpty()) {
                            oj7 messagesStorage3 = eu7Var.getMessagesStorage();
                            messagesStorage3.a.c(new qi7(messagesStorage3, du7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            oj7 messagesStorage4 = eu7Var.getMessagesStorage();
                            messagesStorage4.a.c(new vc7(messagesStorage4, du7Var, (byte) 25));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    eu7Var.Z(false);
                }
                eu7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = eu7Var.W;
                ArrayList arrayList6 = eu7Var.b;
                if (d21.a) {
                    ue4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    eu7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    ue4.g(e5, true);
                    return;
                }
                break;
            default:
                eu7Var.getNotificationCenter().a(eu7Var, ds7.Y1);
                break;
        }
    }
}
