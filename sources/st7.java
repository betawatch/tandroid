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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class st7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;

    public /* synthetic */ st7(fu7 fu7Var, byte b) {
        this.a = b;
        this.b = fu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        boolean z = false;
        boolean z2 = false;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = fu7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    u87 u87Var = (u87) arrayList.get(i);
                    long B0 = u87.B0(u87Var.k);
                    TLRPC.Message message = u87Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !vh3.B(B0) && (u87Var.k.peer_id.channel_id == 0 || u87Var.A4())) {
                        arrayList2.add(0, u87Var);
                    }
                }
                if (!arrayList2.isEmpty() && !pl.p2(false) && !mka.A) {
                    pl.e3(new ut7(fu7Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    fu7Var.R();
                    break;
                } else {
                    fu7.m0.b(fu7Var.e0, null);
                    fu7Var.Z(true);
                    break;
                }
                break;
            case 2:
                fu7Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - fu7Var.X) > 100) {
                        fu7Var.X = SystemClock.elapsedRealtime();
                        if (fu7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            fu7Var.Y = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: bu7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    ve4.g(e, true);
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
                                                    ve4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = fu7Var.a0;
                        if (i3 == 0 && !fu7Var.c0) {
                            fu7Var.c0 = true;
                            i3 = fu7Var.Y.load(a.b, R.raw.sound_out, 1);
                            fu7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                fu7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                ve4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
                break;
            case 4:
                fu7Var.Z(false);
                break;
            case 5:
                fu7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (fu7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            fu7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: bu7
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    ve4.g(e3, true);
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
                                                    ve4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = fu7Var.Z;
                        if (i5 == 0 && !fu7Var.b0) {
                            fu7Var.b0 = true;
                            i5 = fu7Var.Y.load(a.b, R.raw.sound_in, 1);
                            fu7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                fu7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                bm6 bm6Var = fu7Var.c;
                ArrayList arrayList3 = fu7Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    u87 u87Var2 = (u87) arrayList3.get(i7);
                    if (u87Var2 != null && u87Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) bm6Var.f(u87.B0(u87Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(u87Var2.f1());
                            if (sparseArray.size() <= 0) {
                                bm6Var.l(u87.B0(u87Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                pj7 messagesStorage = fu7Var.getMessagesStorage();
                messagesStorage.a.b(new mh7(messagesStorage, (byte) 17));
                if (z4) {
                    fu7Var.Z(false);
                    break;
                }
                break;
            case 7:
                fu7Var.A();
                break;
            case 8:
                ArrayList arrayList4 = fu7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                fu7Var.F.b();
                pj7 messagesStorage2 = fu7Var.getMessagesStorage();
                messagesStorage2.a.b(new mh7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    fu7Var.Z(false);
                    break;
                }
                break;
            case 9:
                bm6 bm6Var2 = fu7Var.h;
                fu7.m0.b(fu7Var.e0, null);
                fu7Var.n.b();
                for (int i8 = 0; i8 < bm6Var2.m(); i8++) {
                    fu7.m0.b(((Integer) bm6Var2.n(i8)).intValue(), null);
                }
                bm6Var2.b();
                break;
            case 10:
                fu7Var.S(fu7Var.t());
                break;
            case 11:
                ArrayList arrayList5 = fu7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    eu7 eu7Var = (eu7) arrayList5.get(i9);
                    Iterator it = eu7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (eu7Var.c.isEmpty()) {
                            pj7 messagesStorage3 = fu7Var.getMessagesStorage();
                            messagesStorage3.a.b(new ri7(messagesStorage3, eu7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            pj7 messagesStorage4 = fu7Var.getMessagesStorage();
                            messagesStorage4.a.b(new hd7(messagesStorage4, eu7Var, (byte) 26));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    fu7Var.Z(false);
                }
                fu7Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = fu7Var.W;
                ArrayList arrayList6 = fu7Var.b;
                if (e21.a) {
                    ve4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    fu7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    ve4.g(e5, true);
                    return;
                }
                break;
            default:
                fu7Var.getNotificationCenter().a(fu7Var, es7.Y1);
                break;
        }
    }
}
