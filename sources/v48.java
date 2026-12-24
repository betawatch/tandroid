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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class v48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;

    public /* synthetic */ v48(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        final byte b2 = 1;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = h58Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    fi7 fi7Var = (fi7) arrayList.get(i);
                    long E0 = fi7.E0(fi7Var.k);
                    TLRPC.Message message = fi7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !km3.B(E0) && (fi7Var.k.peer_id.channel_id == 0 || fi7Var.L4())) {
                        arrayList2.add(0, fi7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !cn.r2(false) && !yxa.A) {
                    cn.g3(new x48(h58Var, arrayList2, z2 ? 1 : 0));
                    break;
                }
                break;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 11 || i2 > 22) {
                    h58Var.R();
                    break;
                } else {
                    h58.p0.b(h58Var.h0, null);
                    h58Var.Z(true);
                    break;
                }
                break;
            case 2:
                h58Var.z();
                break;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - h58Var.a0) > 100) {
                        h58Var.a0 = SystemClock.elapsedRealtime();
                        if (h58Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            h58Var.b0 = soundPool;
                            final boolean z3 = z ? 1 : 0;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: d58
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (z3) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e) {
                                                    tk4.g(e, true);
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
                                                    tk4.g(e2, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i3 = h58Var.d0;
                        if (i3 == 0 && !h58Var.f0) {
                            h58Var.f0 = true;
                            i3 = h58Var.b0.load(a.b, R.raw.sound_out, 1);
                            h58Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                h58Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e) {
                                tk4.g(e, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
                break;
            case 4:
                h58Var.Z(false);
                break;
            case 5:
                h58Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (h58Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            h58Var.b0 = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: d58
                                @Override // android.media.SoundPool.OnLoadCompleteListener
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (b2) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    break;
                                                } catch (Exception e3) {
                                                    tk4.g(e3, true);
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
                                                    tk4.g(e22, true);
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        int i5 = h58Var.c0;
                        if (i5 == 0 && !h58Var.e0) {
                            h58Var.e0 = true;
                            i5 = h58Var.b0.load(a.b, R.raw.sound_in, 1);
                            h58Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                h58Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                break;
                            } catch (Exception e3) {
                                tk4.g(e3, true);
                                return;
                            }
                        }
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                        return;
                    }
                }
                break;
            case 6:
                mv6 mv6Var = h58Var.c;
                ArrayList arrayList3 = h58Var.a;
                int i7 = 0;
                boolean z4 = false;
                while (i7 < arrayList3.size()) {
                    fi7 fi7Var2 = (fi7) arrayList3.get(i7);
                    if (fi7Var2 != null && fi7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) mv6Var.f(fi7.E0(fi7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(fi7Var2.i1());
                            if (sparseArray.size() <= 0) {
                                mv6Var.l(fi7.E0(fi7Var2.k));
                            }
                        }
                        z4 = true;
                    }
                    i7++;
                    z4 = z4;
                }
                et7 messagesStorage = h58Var.getMessagesStorage();
                messagesStorage.a.b(new cr7(messagesStorage, (byte) 18));
                if (z4) {
                    h58Var.Z(false);
                    break;
                }
                break;
            case 7:
                h58Var.A();
                break;
            case 8:
                ArrayList arrayList4 = h58Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                h58Var.I.b();
                et7 messagesStorage2 = h58Var.getMessagesStorage();
                messagesStorage2.a.b(new cr7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    h58Var.Z(false);
                    break;
                }
                break;
            case 9:
                mv6 mv6Var2 = h58Var.h;
                h58.p0.b(h58Var.h0, null);
                h58Var.n.b();
                for (int i8 = 0; i8 < mv6Var2.m(); i8++) {
                    h58.p0.b(((Integer) mv6Var2.n(i8)).intValue(), null);
                }
                mv6Var2.b();
                break;
            case 10:
                h58Var.S(h58Var.t());
                break;
            case 11:
                ArrayList arrayList5 = h58Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z5 = false;
                while (i9 < arrayList5.size()) {
                    g58 g58Var = (g58) arrayList5.get(i9);
                    Iterator it = g58Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z5 = true;
                        }
                    }
                    if (z5) {
                        if (g58Var.c.isEmpty()) {
                            et7 messagesStorage3 = h58Var.getMessagesStorage();
                            messagesStorage3.a.b(new hs7(messagesStorage3, g58Var.a, b2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            et7 messagesStorage4 = h58Var.getMessagesStorage();
                            messagesStorage4.a.b(new ar7(messagesStorage4, g58Var, (byte) 13));
                        }
                    }
                    i9++;
                    z5 = z5;
                }
                if (z5) {
                    h58Var.Z(false);
                }
                h58Var.d0();
                break;
            case 12:
                PowerManager.WakeLock wakeLock = h58Var.Z;
                ArrayList arrayList6 = h58Var.b;
                if (g41.a) {
                    tk4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    h58Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        break;
                    }
                } catch (Exception e5) {
                    tk4.g(e5, true);
                    return;
                }
                break;
            default:
                h58Var.getNotificationCenter().a(h58Var, j38.a2);
                break;
        }
    }
}
