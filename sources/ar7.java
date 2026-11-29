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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr7 b;

    public /* synthetic */ ar7(nr7 nr7Var, byte b) {
        this.a = b;
        this.b = nr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = nr7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    s67 s67Var = (s67) arrayList.get(i);
                    long B0 = s67.B0(s67Var.k);
                    TLRPC.Message message = s67Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !fh3.B(B0) && (s67Var.k.peer_id.channel_id == 0 || s67Var.z4())) {
                        arrayList2.add(0, s67Var);
                    }
                }
                if (!arrayList2.isEmpty() && !hm.n2(false) && !rha.B) {
                    hm.c3(new cr7(nr7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    nr7Var.R();
                    break;
                } else {
                    nr7.m0.b(nr7Var.e0, null);
                    nr7Var.Z(true);
                    break;
                }
                break;
            case 2:
                nr7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - nr7Var.X) > 100) {
                        nr7Var.X = SystemClock.elapsedRealtime();
                        if (nr7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            nr7Var.Y = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: jr7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    fd4.g(e, true);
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
                                                    fd4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = nr7Var.a0;
                        if (i3 == 0 && !nr7Var.c0) {
                            nr7Var.c0 = true;
                            i3 = nr7Var.Y.load(a.b, R.raw.sound_out, 1);
                            nr7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                nr7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                fd4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
                break;
            case 4:
                nr7Var.Z(false);
                break;
            case 5:
                nr7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (nr7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            nr7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: jr7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    fd4.g(e3, true);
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
                                                    fd4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = nr7Var.Z;
                        if (i5 == 0 && !nr7Var.b0) {
                            nr7Var.b0 = true;
                            i5 = nr7Var.Y.load(a.b, R.raw.sound_in, 1);
                            nr7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                nr7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                zj6 zj6Var = nr7Var.c;
                ArrayList arrayList3 = nr7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    s67 s67Var2 = (s67) arrayList3.get(i7);
                    if (s67Var2 != null && s67Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) zj6Var.f(s67.B0(s67Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(s67Var2.e1());
                            if (sparseArray.size() <= 0) {
                                zj6Var.l(s67.B0(s67Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                nh7 messagesStorage = nr7Var.getMessagesStorage();
                messagesStorage.a.c(new lf7(messagesStorage, (byte) 16));
                if (z4) {
                    nr7Var.Z(false);
                    break;
                }
                break;
            case 7:
                nr7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = nr7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                nr7Var.F.b();
                nh7 messagesStorage2 = nr7Var.getMessagesStorage();
                messagesStorage2.a.c(new lf7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    nr7Var.Z(false);
                    break;
                }
                break;
            case 9:
                zj6 zj6Var2 = nr7Var.h;
                nr7.m0.b(nr7Var.e0, null);
                nr7Var.n.b();
                for (int i8 = 0; i8 < zj6Var2.m(); i8++) {
                    nr7.m0.b(((Integer) zj6Var2.n(i8)).intValue(), null);
                }
                zj6Var2.b();
                break;
            case 10:
                nr7Var.S(nr7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = nr7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    mr7 mr7Var = (mr7) arrayList5.get(i9);
                    Iterator it = mr7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (mr7Var.c.isEmpty()) {
                            nh7 messagesStorage3 = nr7Var.getMessagesStorage();
                            messagesStorage3.a.c(new pg7(messagesStorage3, mr7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            nh7 messagesStorage4 = nr7Var.getMessagesStorage();
                            messagesStorage4.a.c(new sa7(messagesStorage4, mr7Var, (byte) 25));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    nr7Var.Z(false);
                }
                nr7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = nr7Var.W;
                ArrayList arrayList6 = nr7Var.b;
                if (f21.a) {
                    fd4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    nr7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    fd4.g(e5, true);
                    return;
                }
                break;
            default:
                nr7Var.getNotificationCenter().a(nr7Var, op7.Y1);
                break;
        }
    }
}
