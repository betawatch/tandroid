// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hr0 extends ih0 {
    public static volatile hr0[] f = new hr0[4];
    public final t25 a;
    public final t25 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public hr0(int i) {
        super(i);
        this.a = new t25((byte) 13);
        this.b = new t25((byte) 13);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        this.e = a.b.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static hr0 b(int i) {
        hr0 hr0Var;
        hr0 hr0Var2 = f[i];
        if (hr0Var2 != null) {
            return hr0Var2;
        }
        synchronized (hr0.class) {
            hr0Var = f[i];
            if (hr0Var == null) {
                hr0[] hr0VarArr = f;
                hr0 hr0Var3 = new hr0(i);
                hr0VarArr[i] = hr0Var3;
                hr0Var = hr0Var3;
            }
        }
        return hr0Var;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return hif.w(rd7.w1(i).b2(Long.valueOf(j)));
        }
        rd7.w1(i).O0(Long.valueOf(-j));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(final TLMethod tLMethod, List list, final Runnable runnable) {
        r2c r2cVar;
        r2c r2cVar2;
        r2c r2cVar3;
        long j;
        long j2;
        String str;
        long D;
        if (list == null || list.isEmpty() || this.c.remove(tLMethod)) {
            return true;
        }
        boolean z = tLMethod instanceof dfe;
        if (z) {
            r2cVar2 = ((dfe) tLMethod).peer;
        } else if (tLMethod instanceof cfe) {
            r2cVar2 = ((cfe) tLMethod).peer;
        } else if (tLMethod instanceof d6e) {
            r2cVar2 = ((d6e) tLMethod).peer;
        } else if (tLMethod instanceof bfe) {
            r2cVar2 = ((bfe) tLMethod).peer;
        } else if (tLMethod instanceof h9e) {
            r2cVar2 = ((h9e) tLMethod).to_peer;
        } else if (tLMethod instanceof efe) {
            r2cVar2 = ((efe) tLMethod).peer;
        } else {
            r2cVar = null;
            final long m = pth.m(r2cVar);
            if (r2cVar != null || m <= 0 || !hif.x(getMessagesController().b2(Long.valueOf(m)))) {
                return true;
            }
            final long[] jArr = new long[list.size()];
            byte b = 0;
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = ((n57) list.get(i)).j1();
            }
            if (z) {
                j2 = ((dfe) tLMethod).random_id;
            } else if (tLMethod instanceof cfe) {
                j2 = ((cfe) tLMethod).random_id;
            } else if (tLMethod instanceof d6e) {
                j2 = ((d6e) tLMethod).random_id;
            } else {
                if (!(tLMethod instanceof bfe)) {
                    if (tLMethod instanceof h9e) {
                        ArrayList<Long> arrayList = ((h9e) tLMethod).random_id;
                        int size = arrayList.size();
                        long j3 = 0;
                        j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Long l = arrayList.get(i2);
                            i2++;
                            j3 = ut6.s(j3, l.longValue());
                            r2cVar = r2cVar;
                        }
                        r2cVar3 = r2cVar;
                        j2 = j3;
                    } else {
                        r2cVar3 = r2cVar;
                        j = 0;
                        if (tLMethod instanceof efe) {
                            ArrayList<w4c> arrayList2 = ((efe) tLMethod).multi_media;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            j2 = 0;
                            while (i3 < size2) {
                                w4c w4cVar = arrayList2.get(i3);
                                i3++;
                                j2 = ut6.s(j2, w4cVar.random_id);
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                    if (!((!z ? ((dfe) tLMethod).reply_to : tLMethod instanceof cfe ? ((cfe) tLMethod).reply_to : tLMethod instanceof d6e ? ((d6e) tLMethod).reply_to : tLMethod instanceof bfe ? ((bfe) tLMethod).reply_to : tLMethod instanceof h9e ? ((h9e) tLMethod).reply_to : tLMethod instanceof efe ? ((efe) tLMethod).reply_to : null) instanceof x3c)) {
                        return true;
                    }
                    if ((tLMethod instanceof h9e) && ((h9e) tLMethod).top_msg_id != 0) {
                        return true;
                    }
                    if (z) {
                        str = ((dfe) tLMethod).message;
                    } else if (tLMethod instanceof cfe) {
                        str = ((cfe) tLMethod).message;
                    } else if (tLMethod instanceof d6e) {
                        str = ((d6e) tLMethod).message;
                    } else {
                        if (tLMethod instanceof efe) {
                            ArrayList<w4c> arrayList3 = ((efe) tLMethod).multi_media;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                w4c w4cVar2 = arrayList3.get(i4);
                                i4++;
                                w4c w4cVar3 = w4cVar2;
                                if (!TextUtils.isEmpty(w4cVar3.message)) {
                                    str = w4cVar3.message;
                                    break;
                                }
                            }
                        }
                        str = null;
                    }
                    if (j2 != j) {
                        D = ~j2;
                    } else {
                        getSendMessagesHelper().getClass();
                        D = u6a.D();
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = md6.M0(2131743331, null);
                    } else if (str.length() > 16) {
                        str = str.substring(0, 16).concat("...");
                    }
                    final String str2 = str;
                    ag7 ag7Var = new ag7() { // from class: zq0
                        @Override // ag7
                        public final void a(int i5) {
                            hr0 hr0Var = hr0.this;
                            TLMethod tLMethod2 = tLMethod;
                            Runnable runnable2 = runnable;
                            if (i5 <= 0) {
                                hr0Var.c.add(tLMethod2);
                                pm.h3(runnable2);
                                return;
                            }
                            boolean z2 = tLMethod2 instanceof h9e;
                            if (z2) {
                                h9e h9eVar = (h9e) tLMethod2;
                                h9eVar.top_msg_id = i5;
                                h9eVar.flags |= 512;
                            } else {
                                x3c x3cVar = new x3c();
                                x3cVar.reply_to_msg_id = i5;
                                if (tLMethod2 instanceof dfe) {
                                    ((dfe) tLMethod2).reply_to = x3cVar;
                                } else if (tLMethod2 instanceof cfe) {
                                    ((cfe) tLMethod2).reply_to = x3cVar;
                                } else if (tLMethod2 instanceof d6e) {
                                    ((d6e) tLMethod2).reply_to = x3cVar;
                                } else if (tLMethod2 instanceof bfe) {
                                    ((bfe) tLMethod2).reply_to = x3cVar;
                                } else if (z2) {
                                    h9e h9eVar2 = (h9e) tLMethod2;
                                    h9eVar2.reply_to = x3cVar;
                                    h9eVar2.flags |= 1;
                                } else if (tLMethod2 instanceof efe) {
                                    ((efe) tLMethod2).reply_to = x3cVar;
                                }
                            }
                            hr0Var.getMessagesStorage().a.b(new s00(hr0Var, jArr, m, i5, runnable2));
                        }
                    };
                    final long m2 = pth.m(r2cVar3);
                    LongSparseArray longSparseArray = this.d;
                    List list2 = (List) longSparseArray.get(m2);
                    if (list2 != null) {
                        list2.add(ag7Var);
                        return false;
                    }
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(ag7Var);
                    longSparseArray.put(m2, arrayList4);
                    b8e b8eVar = new b8e();
                    b8eVar.title = TextUtils.isEmpty(str2) ? "#New Chat" : str2;
                    b8eVar.title_missing = true;
                    b8eVar.peer = r2cVar3;
                    b8eVar.random_id = D;
                    final long j4 = D;
                    getConnectionsManager().sendRequestTyped(b8eVar, new mc(b), new qjf() { // from class: br0
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            ArrayList<e2d> arrayList5;
                            k8d k8dVar = (k8d) obj;
                            hr0 hr0Var = hr0.this;
                            long j5 = m2;
                            if (k8dVar == null) {
                                hr0Var.g(-1, j5);
                                return;
                            }
                            ArrayList<e2d> arrayList6 = k8dVar.updates;
                            int size4 = arrayList6.size();
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                e2d e2dVar = arrayList6.get(i7);
                                i7++;
                                e2d e2dVar2 = e2dVar;
                                if (e2dVar2 instanceof z4d) {
                                    z4d z4dVar = (z4d) e2dVar2;
                                    arrayList5 = arrayList6;
                                    if (z4dVar.random_id == j4) {
                                        i5 = z4dVar.id;
                                    }
                                } else {
                                    arrayList5 = arrayList6;
                                    if (e2dVar2 instanceof l5d) {
                                        a9c a9cVar = ((l5d) e2dVar2).message;
                                        if (i6 == 0 && a9cVar != null && (a9cVar.action instanceof qcc) && n57.E0(a9cVar) == j5) {
                                            i6 = a9cVar.id;
                                        }
                                    }
                                }
                                arrayList6 = arrayList5;
                            }
                            if (i5 == 0) {
                                i5 = i6;
                            }
                            hr0Var.getMessagesController().d4(k8dVar, false);
                            if (i5 == 0) {
                                hr0Var.g(-1, j5);
                                return;
                            }
                            yvb yvbVar = new yvb();
                            ogc ogcVar = new ogc();
                            qcc qccVar = new qcc();
                            String str3 = str2;
                            qccVar.title = str3;
                            ogcVar.action = qccVar;
                            ogcVar.peer_id = hr0Var.getMessagesController().C1(j5);
                            ogcVar.dialog_id = j5;
                            ogcVar.id = i5;
                            ogcVar.date = (int) (System.currentTimeMillis() / 1000);
                            yvbVar.id = i5;
                            yvbVar.my = true;
                            yvbVar.topicStartMessage = ogcVar;
                            yvbVar.title = str3;
                            yvbVar.top_message = i5;
                            yvbVar.topMessage = ogcVar;
                            yvbVar.from_id = hr0Var.getMessagesController().C1(hr0Var.getUserConfig().n);
                            yvbVar.notify_settings = new imc();
                            yvbVar.icon_color = 0;
                            yvbVar.title_missing = true;
                            hr0Var.getMessagesController().m4.r(j5, yvbVar, true);
                            hr0Var.g(i5, j5);
                            hr0Var.getNotificationCenter().k(jq7.S5, new fr0(j5, i5));
                        }
                    });
                    return false;
                }
                j2 = ((bfe) tLMethod).random_id;
            }
            r2cVar3 = r2cVar;
            j = 0;
            if (!((!z ? ((dfe) tLMethod).reply_to : tLMethod instanceof cfe ? ((cfe) tLMethod).reply_to : tLMethod instanceof d6e ? ((d6e) tLMethod).reply_to : tLMethod instanceof bfe ? ((bfe) tLMethod).reply_to : tLMethod instanceof h9e ? ((h9e) tLMethod).reply_to : tLMethod instanceof efe ? ((efe) tLMethod).reply_to : null) instanceof x3c)) {
            }
        }
        r2cVar = r2cVar2;
        final long m3 = pth.m(r2cVar);
        return r2cVar != null ? true : true;
    }

    public final boolean c(int i, long j) {
        LongSparseArray v = this.a.v(j, i);
        if (v != null && v.size() > 0) {
            int size = v.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((cr0) v.valueAt(i2)).e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e(long j, long j2) {
        return this.e.getBoolean(j + "_" + j2, false);
    }

    public final void f(long j, int i, long j2) {
        long j3 = i;
        cr0 cr0Var = (cr0) this.a.G(j, j3, j2);
        if (cr0Var == null) {
            return;
        }
        getNotificationCenter().k(jq7.U5, new dr0(j, cr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ag7) it.next()).a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        t25 t25Var;
        long j3 = i;
        t25 t25Var2 = this.a;
        long j4 = j;
        LongSparseArray v = t25Var2.v(j4, j3);
        if (v != null) {
            int size = v.size();
            int i2 = 0;
            while (i2 < size) {
                cr0 cr0Var = (cr0) v.valueAt(i2);
                if (cr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(jq7.U5, new dr0(j4, cr0Var.b, j5));
                    t25Var = t25Var2;
                    t25Var.G(j, j5, cr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    t25Var = t25Var2;
                }
                i2++;
                j4 = j;
                t25Var2 = t25Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        this.e.edit().putBoolean(j + "_" + j2, z).apply();
    }
}
