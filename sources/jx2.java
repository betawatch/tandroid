// default package

import android.accounts.Account;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jx2 extends ph0 {
    public static Locale r0;
    public static Collator s0;
    public static final String[] t0 = {"lookup", "data1", "data2", "data3", "display_name", "account_type"};
    public static final String[] u0 = {"lookup", "data2", "data3", "data5"};
    public static volatile jx2[] v0 = new jx2[4];
    public boolean H;
    public final HashMap I;
    public byte J;
    public byte K;
    public int L;
    public final int[] M;
    public ArrayList N;
    public ArrayList O;
    public ArrayList P;
    public ArrayList Q;
    public ArrayList R;
    public ArrayList S;
    public ArrayList T;
    public ArrayList U;
    public ArrayList V;
    public ArrayList W;
    public ArrayList X;
    public ArrayList Y;
    public ArrayList Z;
    public Account a;
    public ArrayList a0;
    public boolean b;
    public o3c b0;
    public final Object c;
    public HashMap c0;
    public boolean d;
    public HashMap d0;
    public boolean e;
    public ArrayList e0;
    public final Object f;
    public HashMap f0;
    public ArrayList g0;
    public boolean h;
    public HashMap h0;
    public ArrayList i0;
    public ConcurrentHashMap j0;
    public HashMap k0;
    public ArrayList l0;
    public HashMap m0;
    public boolean n;
    public ArrayList n0;
    public HashMap o0;
    public HashMap p0;
    public int q0;
    public boolean r;
    public boolean s;
    public String w;
    public final ArrayList x;
    public String y;

    public jx2(int i) {
        super(i);
        this.c = new Object();
        this.f = new Object();
        this.w = "";
        this.x = new ArrayList();
        HashMap hashMap = new HashMap();
        this.I = hashMap;
        this.M = new int[15];
        this.c0 = new HashMap();
        this.d0 = new HashMap();
        this.e0 = new ArrayList();
        this.f0 = new HashMap();
        this.g0 = new ArrayList();
        this.h0 = new HashMap();
        this.i0 = new ArrayList();
        this.j0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.k0 = new HashMap();
        this.l0 = new ArrayList();
        this.m0 = new HashMap();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.p0 = new HashMap();
        if (mk7.w1(this.currentAccount).d4.getBoolean("needGetStatuses", false)) {
            I();
        }
        hashMap.put("À", "A");
        hashMap.put("Á", "A");
        hashMap.put("Ä", "A");
        hashMap.put("Ù", "U");
        hashMap.put("Ú", "U");
        hashMap.put("Ü", "U");
        hashMap.put("Ì", "I");
        hashMap.put("Í", "I");
        hashMap.put("Ï", "I");
        hashMap.put("È", "E");
        hashMap.put("É", "E");
        hashMap.put("Ê", "E");
        hashMap.put("Ë", "E");
        hashMap.put("Ò", "O");
        hashMap.put("Ó", "O");
        hashMap.put("Ö", "O");
        hashMap.put("Ç", "C");
        hashMap.put("Ñ", "N");
        hashMap.put("Ÿ", "Y");
        hashMap.put("Ý", "Y");
        hashMap.put("Ţ", "Y");
        if (i == 0) {
            Utilities.e.b(new nw2(this, (byte) 6));
        }
    }

    public static String m(int i, String str, String str2) {
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str2 == null && i > 0 && str.contains(" ")) {
            int indexOf = str.indexOf(" ");
            String substring = str.substring(indexOf + 1);
            str = str.substring(0, indexOf);
            str2 = substring;
        }
        if (str2 != null) {
            str2 = str2.trim();
        }
        StringBuilder sb = new StringBuilder((str != null ? str.length() : 0) + (str2 != null ? str2.length() : 0) + 1);
        if (fj6.b0 == 1) {
            if (str == null || str.length() <= 0) {
                if (str2 != null && str2.length() > 0) {
                    if (i > 0 && str2.length() > i + 2) {
                        return str2.substring(0, i).concat("…");
                    }
                    sb.append(str2);
                }
            } else {
                if (i > 0 && str.length() > i + 2) {
                    return str.substring(0, i).concat("…");
                }
                sb.append(str);
                if (str2 != null && str2.length() > 0) {
                    sb.append(" ");
                    if (i > 0) {
                        if (str2.length() + sb.length() > i) {
                            sb.append(str2.charAt(0));
                        }
                    }
                    sb.append(str2);
                }
            }
        } else if (str2 == null || str2.length() <= 0) {
            if (str != null && str.length() > 0) {
                if (i > 0 && str.length() > i + 2) {
                    return str.substring(0, i).concat("…");
                }
                sb.append(str);
            }
        } else {
            if (i > 0 && str2.length() > i + 2) {
                return str2.substring(0, i).concat("…");
            }
            sb.append(str2);
            if (str != null && str.length() > 0) {
                sb.append(" ");
                if (i > 0) {
                    if (str.length() + sb.length() > i) {
                        sb.append(str.charAt(0));
                    }
                }
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static String n(k2d k2dVar) {
        return k2dVar == null ? "" : m(0, k2dVar.first_name, k2dVar.last_name);
    }

    public static String o(String str, String str2) {
        return m(0, str, str2);
    }

    public static String p(TLObject tLObject) {
        return tLObject instanceof k2d ? n((k2d) tLObject) : tLObject instanceof bxb ? ((bxb) tLObject).title : fj6.M0(2131748970, null);
    }

    public static HashMap q(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            gx2 gx2Var = new gx2();
            gx2 gx2Var2 = (gx2) entry.getValue();
            gx2Var.h.addAll(gx2Var2.h);
            gx2Var.e.addAll(gx2Var2.e);
            gx2Var.f.addAll(gx2Var2.f);
            gx2Var.g.addAll(gx2Var2.g);
            gx2Var.i = gx2Var2.i;
            gx2Var.j = gx2Var2.j;
            gx2Var.a = gx2Var2.a;
            String str = gx2Var2.b;
            gx2Var.b = str;
            hashMap2.put(str, gx2Var);
        }
        return hashMap2;
    }

    public static jx2 r(int i) {
        jx2 jx2Var;
        jx2 jx2Var2 = v0[i];
        if (jx2Var2 != null) {
            return jx2Var2;
        }
        synchronized (jx2.class) {
            jx2Var = v0[i];
            if (jx2Var == null) {
                jx2[] jx2VarArr = v0;
                jx2 jx2Var3 = new jx2(i);
                jx2VarArr[i] = jx2Var3;
                jx2Var = jx2Var3;
            }
        }
        return jx2Var;
    }

    public static Collator u() {
        if (s0 == null || r0 != Locale.getDefault()) {
            try {
                Locale locale = Locale.getDefault();
                r0 = locale;
                Collator collator = Collator.getInstance(locale);
                s0 = collator;
                collator.setStrength(1);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        if (s0 == null) {
            try {
                Collator collator2 = Collator.getInstance();
                s0 = collator2;
                collator2.setStrength(1);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        if (s0 == null) {
            s0 = new fx2();
        }
        return s0;
    }

    public static boolean w() {
        return a.b.checkSelfPermission("android.permission.READ_CONTACTS") == 0;
    }

    public static boolean z(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= '0' && charAt <= '9') {
                i++;
            }
        }
        return i > 3;
    }

    public final void A(long j, boolean z) {
        synchronized (this.c) {
            this.b = true;
        }
        if (z) {
            if (z21.a) {
                ug4.b("load contacts from cache");
            }
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new rk7(messagesStorage, (byte) 20));
            return;
        }
        if (z21.a) {
            ug4.b("load contacts from server");
        }
        bwd bwdVar = new bwd();
        bwdVar.hash = j;
        getConnectionsManager().sendRequest(bwdVar, new ww2(this, j, (byte) 0));
    }

    public final void B() {
        if (this.J == 0) {
            this.J = (byte) 1;
            getConnectionsManager().sendRequest(new cnd((byte) 7), new mw2(this, (byte) 0));
        }
    }

    public final void C() {
        D(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(boolean z) {
        byte b = 1;
        if (this.K == 0) {
            this.K = (byte) 1;
            getConnectionsManager().sendRequest(new cnd(b), new mw2(this, (byte) 2));
        }
        B();
        int i = 0;
        while (true) {
            int[] iArr = this.M;
            if (i >= iArr.length) {
                getNotificationCenter().k(ex7.m0, new Object[0]);
                return;
            }
            if (z) {
                if (iArr[i] == 1) {
                    i++;
                }
                iArr[i] = 1;
                tnd tndVar = new tnd();
                switch (i) {
                    case 0:
                        tndVar.key = x8c.y;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 1:
                        tndVar.key = x8c.d;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 2:
                        tndVar.key = x8c.h;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 3:
                        tndVar.key = x8c.r;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 4:
                        tndVar.key = x8c.s;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 5:
                        tndVar.key = x8c.e;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 6:
                        tndVar.key = x8c.n;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 7:
                        tndVar.key = x8c.b;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 8:
                        tndVar.key = x8c.H;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 9:
                        tndVar.key = x8c.a;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 11:
                        tndVar.key = x8c.c;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 12:
                        tndVar.key = x8c.x;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 13:
                        tndVar.key = x8c.f;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                    case 14:
                        tndVar.key = x8c.w;
                        getConnectionsManager().sendRequest(tndVar, new j32(this, i, b));
                        break;
                }
                i++;
            } else {
                if (iArr[i] != 0) {
                    i++;
                }
                iArr[i] = 1;
                tnd tndVar2 = new tnd();
                switch (i) {
                }
                i++;
            }
        }
    }

    public final void E(HashMap hashMap, ArrayList arrayList, HashMap hashMap2, boolean z) {
        Utilities.e.b(new jga(this, z, new ArrayList(this.i0), hashMap2, hashMap, arrayList));
    }

    public final void F(final HashMap hashMap, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6) {
        if (z2 || this.r) {
            Utilities.e.b(new Runnable() { // from class: dx2
                /* JADX WARN: Code restructure failed: missing block: B:148:0x017c, code lost:
                
                    if (r6.j.equals(r4.j) == false) goto L51;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:49:0x0167, code lost:
                
                    if (r6.i.equals(r4.i) != false) goto L47;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x017e, code lost:
                
                    r5 = true;
                 */
                /* JADX WARN: Removed duplicated region for block: B:104:0x029b  */
                /* JADX WARN: Removed duplicated region for block: B:194:0x04ee  */
                /* JADX WARN: Removed duplicated region for block: B:196:0x050a  */
                /* JADX WARN: Removed duplicated region for block: B:198:0x0518  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x021c  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    boolean z7;
                    ArrayList arrayList;
                    boolean z8;
                    HashMap hashMap2;
                    HashMap hashMap3;
                    HashMap hashMap4;
                    HashMap hashMap5;
                    HashMap hashMap6;
                    int i;
                    int i2;
                    HashMap hashMap7;
                    HashMap hashMap8;
                    final int i3;
                    gx2 gx2Var;
                    boolean z9;
                    HashMap hashMap9;
                    HashMap hashMap10;
                    HashMap hashMap11;
                    HashMap hashMap12;
                    int i4;
                    int indexOf;
                    HashMap hashMap13;
                    int i5;
                    HashMap hashMap14;
                    int i6;
                    boolean z10;
                    boolean z11;
                    final jx2 jx2Var = jx2.this;
                    HashMap hashMap15 = hashMap;
                    boolean z12 = z3;
                    boolean z13 = z;
                    boolean z14 = z2;
                    boolean z15 = z4;
                    boolean z16 = z5;
                    boolean z17 = z6;
                    HashMap hashMap16 = new HashMap();
                    Iterator it = hashMap15.entrySet().iterator();
                    while (it.hasNext()) {
                        gx2 gx2Var2 = (gx2) ((Map.Entry) it.next()).getValue();
                        for (int i7 = 0; i7 < gx2Var2.g.size(); i7++) {
                            hashMap16.put((String) gx2Var2.g.get(i7), gx2Var2);
                        }
                    }
                    if (z21.a) {
                        ug4.b("start read contacts from phone");
                    }
                    if (!z12) {
                        jx2Var.e();
                    }
                    HashMap H = jx2Var.H();
                    HashMap hashMap17 = new HashMap();
                    HashMap hashMap18 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = H.entrySet().iterator();
                    while (it2.hasNext()) {
                        gx2 gx2Var3 = (gx2) ((Map.Entry) it2.next()).getValue();
                        int size = gx2Var3.g.size();
                        boolean z18 = z17;
                        int i8 = 0;
                        while (true) {
                            z11 = z13;
                            if (i8 >= size) {
                                break;
                            }
                            hashMap18.put(((String) gx2Var3.g.get(i8)).substring(Math.max(0, r2.length() - 7)), gx2Var3);
                            i8++;
                            z13 = z11;
                            z14 = z14;
                        }
                        boolean z19 = z14;
                        String a = gx2.a(gx2Var3.i, gx2Var3.j);
                        ArrayList arrayList3 = (ArrayList) hashMap17.get(a);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            hashMap17.put(a, arrayList3);
                            arrayList2.add(a);
                        }
                        arrayList3.add(gx2Var3);
                        z17 = z18;
                        z13 = z11;
                        z14 = z19;
                    }
                    boolean z20 = z17;
                    boolean z21 = z13;
                    final boolean z22 = z14;
                    HashMap hashMap19 = new HashMap();
                    int size2 = hashMap15.size();
                    ArrayList arrayList4 = new ArrayList();
                    if (hashMap15.isEmpty()) {
                        z7 = z12;
                        arrayList = arrayList2;
                        z8 = z16;
                        hashMap2 = H;
                        hashMap3 = hashMap17;
                        hashMap4 = hashMap18;
                        if (z21) {
                            i = 0;
                            for (Map.Entry entry : hashMap2.entrySet()) {
                                gx2 gx2Var4 = (gx2) entry.getValue();
                                int i9 = i;
                                int i10 = 0;
                                while (i10 < gx2Var4.e.size()) {
                                    if (!z15) {
                                        String str = (String) gx2Var4.g.get(i10);
                                        String substring = str.substring(Math.max(0, str.length() - 7));
                                        zzb zzbVar = (zzb) jx2Var.o0.get(str);
                                        if (zzbVar != null) {
                                            k2d b2 = jx2Var.getMessagesController().b2(Long.valueOf(zzbVar.user_id));
                                            if (b2 != null) {
                                                i9++;
                                                String str2 = b2.first_name;
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                String str3 = b2.last_name;
                                                if (str3 == null) {
                                                    str3 = "";
                                                }
                                                if ((str2.equals(gx2Var4.i) && str3.equals(gx2Var4.j)) || (TextUtils.isEmpty(gx2Var4.i) && TextUtils.isEmpty(gx2Var4.j))) {
                                                    hashMap7 = hashMap19;
                                                    hashMap8 = hashMap15;
                                                    i10++;
                                                    hashMap15 = hashMap8;
                                                    hashMap19 = hashMap7;
                                                }
                                            }
                                        } else if (jx2Var.p0.containsKey(substring)) {
                                            i9++;
                                        }
                                    }
                                    t5c t5cVar = new t5c();
                                    hashMap7 = hashMap19;
                                    hashMap8 = hashMap15;
                                    t5cVar.client_id = gx2Var4.a | (i10 << 32);
                                    t5cVar.first_name = gx2Var4.i;
                                    t5cVar.last_name = gx2Var4.j;
                                    t5cVar.phone = (String) gx2Var4.e.get(i10);
                                    arrayList4.add(t5cVar);
                                    i10++;
                                    hashMap15 = hashMap8;
                                    hashMap19 = hashMap7;
                                }
                                i = i9;
                            }
                            hashMap5 = hashMap19;
                            hashMap6 = hashMap15;
                        } else {
                            hashMap5 = hashMap19;
                            hashMap6 = hashMap15;
                            i = 0;
                        }
                        i2 = 0;
                    } else {
                        Iterator it3 = H.entrySet().iterator();
                        i2 = 0;
                        int i11 = 0;
                        while (it3.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it3.next();
                            String str4 = (String) entry2.getKey();
                            Iterator it4 = it3;
                            gx2 gx2Var5 = (gx2) entry2.getValue();
                            gx2 gx2Var6 = (gx2) hashMap15.get(str4);
                            boolean z23 = z12;
                            ArrayList arrayList5 = arrayList2;
                            if (gx2Var6 == null) {
                                for (int i12 = 0; i12 < gx2Var5.g.size(); i12++) {
                                    gx2Var = (gx2) hashMap16.get(gx2Var5.g.get(i12));
                                    if (gx2Var != null) {
                                        str4 = gx2Var.b;
                                        break;
                                    }
                                }
                            }
                            gx2Var = gx2Var6;
                            if (gx2Var != null) {
                                gx2Var5.l = gx2Var.l;
                                if (TextUtils.isEmpty(gx2Var5.i)) {
                                    z9 = z16;
                                } else {
                                    z9 = z16;
                                }
                                if (!TextUtils.isEmpty(gx2Var5.j)) {
                                }
                            } else {
                                z9 = z16;
                            }
                            boolean z24 = false;
                            if (gx2Var == null || z24) {
                                hashMap9 = hashMap16;
                                hashMap10 = H;
                                hashMap11 = hashMap17;
                                hashMap12 = hashMap18;
                                while (i4 < gx2Var5.e.size()) {
                                    String str5 = (String) gx2Var5.g.get(i4);
                                    str5.substring(Math.max(0, str5.length() - 7));
                                    hashMap19.put(str5, gx2Var5);
                                    if (gx2Var != null && (indexOf = gx2Var.g.indexOf(str5)) != -1) {
                                        Integer num = (Integer) gx2Var.h.get(indexOf);
                                        gx2Var5.h.set(i4, num);
                                        i4 = num.intValue() == 1 ? i4 + 1 : 0;
                                    }
                                    if (z21) {
                                        if (!z24) {
                                            if (jx2Var.o0.containsKey(str5)) {
                                                i11++;
                                            } else {
                                                i2++;
                                            }
                                        }
                                        t5c t5cVar2 = new t5c();
                                        t5cVar2.client_id = gx2Var5.a | (i4 << 32);
                                        t5cVar2.first_name = gx2Var5.i;
                                        t5cVar2.last_name = gx2Var5.j;
                                        t5cVar2.phone = (String) gx2Var5.e.get(i4);
                                        arrayList4.add(t5cVar2);
                                        i2 = i2;
                                    }
                                }
                                if (gx2Var != null) {
                                    hashMap15.remove(str4);
                                }
                            } else {
                                int i13 = 0;
                                while (i13 < gx2Var5.e.size()) {
                                    String str6 = (String) gx2Var5.g.get(i13);
                                    HashMap hashMap20 = hashMap16;
                                    HashMap hashMap21 = hashMap17;
                                    String substring2 = str6.substring(Math.max(0, str6.length() - 7));
                                    hashMap19.put(str6, gx2Var5);
                                    int indexOf2 = gx2Var.g.indexOf(str6);
                                    if (z21) {
                                        i5 = indexOf2;
                                        zzb zzbVar2 = (zzb) jx2Var.o0.get(str6);
                                        if (zzbVar2 != null) {
                                            hashMap14 = hashMap18;
                                            hashMap13 = H;
                                            k2d b22 = jx2Var.getMessagesController().b2(Long.valueOf(zzbVar2.user_id));
                                            if (b22 != null) {
                                                i11++;
                                                if (TextUtils.isEmpty(b22.first_name) && TextUtils.isEmpty(b22.last_name) && (!TextUtils.isEmpty(gx2Var5.i) || !TextUtils.isEmpty(gx2Var5.j))) {
                                                    z10 = true;
                                                    i5 = -1;
                                                    i6 = i5;
                                                    if (i6 != -1) {
                                                        gx2Var5.h.set(i13, (Integer) gx2Var.h.get(i6));
                                                        gx2Var.e.remove(i6);
                                                        gx2Var.g.remove(i6);
                                                        gx2Var.h.remove(i6);
                                                        gx2Var.f.remove(i6);
                                                    } else if (z21) {
                                                        if (!z10) {
                                                            zzb zzbVar3 = (zzb) jx2Var.o0.get(str6);
                                                            if (zzbVar3 != null) {
                                                                k2d b23 = jx2Var.getMessagesController().b2(Long.valueOf(zzbVar3.user_id));
                                                                if (b23 != null) {
                                                                    i11++;
                                                                    String str7 = b23.first_name;
                                                                    if (str7 == null) {
                                                                        str7 = "";
                                                                    }
                                                                    String str8 = b23.last_name;
                                                                    if (str8 == null) {
                                                                        str8 = "";
                                                                    }
                                                                    if (str7.equals(gx2Var5.i)) {
                                                                        if (str8.equals(gx2Var5.j)) {
                                                                        }
                                                                    }
                                                                    if (TextUtils.isEmpty(gx2Var5.i) && TextUtils.isEmpty(gx2Var5.j)) {
                                                                    }
                                                                } else {
                                                                    i2++;
                                                                }
                                                            } else if (jx2Var.p0.containsKey(substring2)) {
                                                                i11++;
                                                            }
                                                        }
                                                        t5c t5cVar3 = new t5c();
                                                        t5cVar3.client_id = gx2Var5.a | (i13 << 32);
                                                        t5cVar3.first_name = gx2Var5.i;
                                                        t5cVar3.last_name = gx2Var5.j;
                                                        t5cVar3.phone = (String) gx2Var5.e.get(i13);
                                                        arrayList4.add(t5cVar3);
                                                    }
                                                    i13++;
                                                    hashMap17 = hashMap21;
                                                    hashMap16 = hashMap20;
                                                    hashMap18 = hashMap14;
                                                    H = hashMap13;
                                                }
                                            }
                                            z10 = false;
                                            i6 = i5;
                                            if (i6 != -1) {
                                            }
                                            i13++;
                                            hashMap17 = hashMap21;
                                            hashMap16 = hashMap20;
                                            hashMap18 = hashMap14;
                                            H = hashMap13;
                                        } else {
                                            hashMap13 = H;
                                            hashMap14 = hashMap18;
                                            if (jx2Var.p0.containsKey(substring2)) {
                                                i11++;
                                            }
                                        }
                                    } else {
                                        hashMap13 = H;
                                        i5 = indexOf2;
                                        hashMap14 = hashMap18;
                                    }
                                    i6 = i5;
                                    z10 = false;
                                    if (i6 != -1) {
                                    }
                                    i13++;
                                    hashMap17 = hashMap21;
                                    hashMap16 = hashMap20;
                                    hashMap18 = hashMap14;
                                    H = hashMap13;
                                }
                                hashMap9 = hashMap16;
                                hashMap10 = H;
                                hashMap11 = hashMap17;
                                hashMap12 = hashMap18;
                                if (gx2Var.e.isEmpty()) {
                                    hashMap15.remove(str4);
                                }
                            }
                            z16 = z9;
                            it3 = it4;
                            z12 = z23;
                            arrayList2 = arrayList5;
                            hashMap17 = hashMap11;
                            hashMap16 = hashMap9;
                            hashMap18 = hashMap12;
                            H = hashMap10;
                        }
                        z7 = z12;
                        arrayList = arrayList2;
                        z8 = z16;
                        HashMap hashMap22 = H;
                        hashMap3 = hashMap17;
                        hashMap4 = hashMap18;
                        if (!z22 && hashMap15.isEmpty() && arrayList4.isEmpty() && size2 == hashMap22.size()) {
                            if (z21.a) {
                                ug4.b("contacts not changed!");
                                return;
                            }
                            return;
                        }
                        if (!z21 || hashMap15.isEmpty() || hashMap22.isEmpty() || !arrayList4.isEmpty()) {
                            hashMap2 = hashMap22;
                        } else {
                            hashMap2 = hashMap22;
                            jx2Var.getMessagesStorage().f1(hashMap2, false, false);
                        }
                        hashMap6 = hashMap15;
                        i = i11;
                        hashMap5 = hashMap19;
                    }
                    if (z21.a) {
                        ug4.b("done processing contacts");
                    }
                    if (!z21) {
                        final HashMap hashMap23 = hashMap2;
                        final HashMap hashMap24 = hashMap5;
                        final ArrayList arrayList6 = arrayList;
                        final HashMap hashMap25 = hashMap3;
                        final HashMap hashMap26 = hashMap4;
                        final byte b = 2;
                        Utilities.d.b(new Runnable() { // from class: rw2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                boolean z25 = z22;
                                HashMap hashMap27 = hashMap23;
                                HashMap hashMap28 = hashMap24;
                                switch (b3) {
                                    case 0:
                                        jx2 jx2Var2 = jx2Var;
                                        ArrayList arrayList7 = jx2Var2.x;
                                        jx2Var2.d0 = hashMap28;
                                        jx2Var2.c0 = hashMap27;
                                        jx2Var2.e = false;
                                        jx2Var2.r = true;
                                        if (z25) {
                                            jx2Var2.h = true;
                                        }
                                        if (!arrayList7.isEmpty() && jx2Var2.h) {
                                            jx2Var2.c(arrayList7, null, null, null);
                                            arrayList7.clear();
                                        }
                                        jx2Var2.getMessagesStorage().f1(hashMap27, false, false);
                                        nm.h3(new vw2(jx2Var2, hashMap25, arrayList6, hashMap26, (byte) 0));
                                        break;
                                    case 1:
                                        jx2 jx2Var3 = jx2Var;
                                        ArrayList arrayList8 = jx2Var3.x;
                                        jx2Var3.d0 = hashMap28;
                                        jx2Var3.c0 = hashMap27;
                                        jx2Var3.e = false;
                                        jx2Var3.r = true;
                                        if (z25) {
                                            jx2Var3.h = true;
                                        }
                                        if (!arrayList8.isEmpty() && jx2Var3.h) {
                                            jx2Var3.c(arrayList8, null, null, null);
                                            arrayList8.clear();
                                        }
                                        nm.h3(new vw2(jx2Var3, hashMap25, arrayList6, hashMap26, (byte) 1));
                                        break;
                                    default:
                                        jx2 jx2Var4 = jx2Var;
                                        ArrayList arrayList9 = jx2Var4.x;
                                        jx2Var4.d0 = hashMap28;
                                        jx2Var4.c0 = hashMap27;
                                        jx2Var4.e = false;
                                        jx2Var4.r = true;
                                        if (z25) {
                                            jx2Var4.h = true;
                                        }
                                        if (!arrayList9.isEmpty() && jx2Var4.h) {
                                            jx2Var4.c(arrayList9, null, null, null);
                                            arrayList9.clear();
                                        }
                                        nm.h3(new vw2(jx2Var4, hashMap25, arrayList6, hashMap26, (byte) 2));
                                        break;
                                }
                            }
                        });
                        if (hashMap23.isEmpty()) {
                            return;
                        }
                        jx2Var.getMessagesStorage().f1(hashMap23, false, false);
                        return;
                    }
                    if (arrayList4.isEmpty()) {
                        final HashMap hashMap27 = hashMap2;
                        final HashMap hashMap28 = hashMap5;
                        final ArrayList arrayList7 = arrayList;
                        final HashMap hashMap29 = hashMap3;
                        final HashMap hashMap30 = hashMap4;
                        final byte b3 = 1;
                        Utilities.d.b(new Runnable() { // from class: rw2
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                boolean z25 = z22;
                                HashMap hashMap272 = hashMap27;
                                HashMap hashMap282 = hashMap28;
                                switch (b32) {
                                    case 0:
                                        jx2 jx2Var2 = jx2Var;
                                        ArrayList arrayList72 = jx2Var2.x;
                                        jx2Var2.d0 = hashMap282;
                                        jx2Var2.c0 = hashMap272;
                                        jx2Var2.e = false;
                                        jx2Var2.r = true;
                                        if (z25) {
                                            jx2Var2.h = true;
                                        }
                                        if (!arrayList72.isEmpty() && jx2Var2.h) {
                                            jx2Var2.c(arrayList72, null, null, null);
                                            arrayList72.clear();
                                        }
                                        jx2Var2.getMessagesStorage().f1(hashMap272, false, false);
                                        nm.h3(new vw2(jx2Var2, hashMap29, arrayList7, hashMap30, (byte) 0));
                                        break;
                                    case 1:
                                        jx2 jx2Var3 = jx2Var;
                                        ArrayList arrayList8 = jx2Var3.x;
                                        jx2Var3.d0 = hashMap282;
                                        jx2Var3.c0 = hashMap272;
                                        jx2Var3.e = false;
                                        jx2Var3.r = true;
                                        if (z25) {
                                            jx2Var3.h = true;
                                        }
                                        if (!arrayList8.isEmpty() && jx2Var3.h) {
                                            jx2Var3.c(arrayList8, null, null, null);
                                            arrayList8.clear();
                                        }
                                        nm.h3(new vw2(jx2Var3, hashMap29, arrayList7, hashMap30, (byte) 1));
                                        break;
                                    default:
                                        jx2 jx2Var4 = jx2Var;
                                        ArrayList arrayList9 = jx2Var4.x;
                                        jx2Var4.d0 = hashMap282;
                                        jx2Var4.c0 = hashMap272;
                                        jx2Var4.e = false;
                                        jx2Var4.r = true;
                                        if (z25) {
                                            jx2Var4.h = true;
                                        }
                                        if (!arrayList9.isEmpty() && jx2Var4.h) {
                                            jx2Var4.c(arrayList9, null, null, null);
                                            arrayList9.clear();
                                        }
                                        nm.h3(new vw2(jx2Var4, hashMap29, arrayList7, hashMap30, (byte) 2));
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (z21.a) {
                        ug4.d("start import contacts");
                    }
                    if (z8 && i2 != 0) {
                        if (i2 >= 30) {
                            i3 = 1;
                        } else if (z22 && size2 == 0 && jx2Var.o0.size() - i > ((jx2Var.o0.size() / 3) << 1)) {
                            i3 = 2;
                        }
                        if (z21.a) {
                            StringBuilder p = eu2.p("new phone book contacts ", i2, " serverContactsInPhonebook ", i, " totalContacts ");
                            p.append(jx2Var.o0.size());
                            ug4.b(p.toString());
                        }
                        if (i3 == 0) {
                            final HashMap hashMap31 = hashMap6;
                            final boolean z25 = z7;
                            nm.h3(new Runnable() { // from class: qw2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    jx2.this.getNotificationCenter().k(ex7.P, Integer.valueOf(i3), hashMap31, Boolean.valueOf(z22), Boolean.valueOf(z25));
                                }
                            });
                            return;
                        }
                        final boolean z26 = z22;
                        if (z20) {
                            final byte b4 = 0;
                            final HashMap hashMap32 = hashMap2;
                            final HashMap hashMap33 = hashMap5;
                            final ArrayList arrayList8 = arrayList;
                            final HashMap hashMap34 = hashMap3;
                            final HashMap hashMap35 = hashMap4;
                            Utilities.d.b(new Runnable() { // from class: rw2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b32 = b4;
                                    boolean z252 = z26;
                                    HashMap hashMap272 = hashMap32;
                                    HashMap hashMap282 = hashMap33;
                                    switch (b32) {
                                        case 0:
                                            jx2 jx2Var2 = jx2Var;
                                            ArrayList arrayList72 = jx2Var2.x;
                                            jx2Var2.d0 = hashMap282;
                                            jx2Var2.c0 = hashMap272;
                                            jx2Var2.e = false;
                                            jx2Var2.r = true;
                                            if (z252) {
                                                jx2Var2.h = true;
                                            }
                                            if (!arrayList72.isEmpty() && jx2Var2.h) {
                                                jx2Var2.c(arrayList72, null, null, null);
                                                arrayList72.clear();
                                            }
                                            jx2Var2.getMessagesStorage().f1(hashMap272, false, false);
                                            nm.h3(new vw2(jx2Var2, hashMap34, arrayList8, hashMap35, (byte) 0));
                                            break;
                                        case 1:
                                            jx2 jx2Var3 = jx2Var;
                                            ArrayList arrayList82 = jx2Var3.x;
                                            jx2Var3.d0 = hashMap282;
                                            jx2Var3.c0 = hashMap272;
                                            jx2Var3.e = false;
                                            jx2Var3.r = true;
                                            if (z252) {
                                                jx2Var3.h = true;
                                            }
                                            if (!arrayList82.isEmpty() && jx2Var3.h) {
                                                jx2Var3.c(arrayList82, null, null, null);
                                                arrayList82.clear();
                                            }
                                            nm.h3(new vw2(jx2Var3, hashMap34, arrayList8, hashMap35, (byte) 1));
                                            break;
                                        default:
                                            jx2 jx2Var4 = jx2Var;
                                            ArrayList arrayList9 = jx2Var4.x;
                                            jx2Var4.d0 = hashMap282;
                                            jx2Var4.c0 = hashMap272;
                                            jx2Var4.e = false;
                                            jx2Var4.r = true;
                                            if (z252) {
                                                jx2Var4.h = true;
                                            }
                                            if (!arrayList9.isEmpty() && jx2Var4.h) {
                                                jx2Var4.c(arrayList9, null, null, null);
                                                arrayList9.clear();
                                            }
                                            nm.h3(new vw2(jx2Var4, hashMap34, arrayList8, hashMap35, (byte) 2));
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        HashMap hashMap36 = hashMap2;
                        ArrayList arrayList9 = arrayList;
                        HashMap hashMap37 = hashMap3;
                        HashMap hashMap38 = hashMap4;
                        boolean[] zArr = {false};
                        HashMap hashMap39 = new HashMap(hashMap36);
                        HashMap hashMap40 = hashMap36;
                        SparseArray sparseArray = new SparseArray();
                        Iterator it5 = hashMap39.entrySet().iterator();
                        while (it5.hasNext()) {
                            gx2 gx2Var7 = (gx2) ((Map.Entry) it5.next()).getValue();
                            sparseArray.put(gx2Var7.a, gx2Var7.b);
                        }
                        jx2Var.q0 = 0;
                        int ceil = (int) Math.ceil(arrayList4.size() / 500.0d);
                        int i14 = 0;
                        while (i14 < ceil) {
                            ArrayList arrayList10 = arrayList9;
                            gwd gwdVar = new gwd();
                            int i15 = i14 * 500;
                            gwdVar.contacts = new ArrayList<>(arrayList4.subList(i15, Math.min(i15 + 500, arrayList4.size())));
                            ConnectionsManager connectionsManager = jx2Var.getConnectionsManager();
                            boolean z27 = z26;
                            boolean[] zArr2 = zArr;
                            HashMap hashMap41 = hashMap37;
                            HashMap hashMap42 = hashMap38;
                            int i16 = ceil;
                            HashMap hashMap43 = hashMap5;
                            HashMap hashMap44 = hashMap40;
                            sw2 sw2Var = new sw2(jx2Var, hashMap39, sparseArray, zArr2, hashMap44, gwdVar, i16, hashMap43, z27, hashMap41, arrayList10, hashMap42);
                            arrayList9 = arrayList10;
                            z26 = z27;
                            hashMap37 = hashMap41;
                            hashMap38 = hashMap42;
                            connectionsManager.sendRequest(gwdVar, sw2Var, 6);
                            i14++;
                            zArr = zArr2;
                            hashMap5 = hashMap43;
                            hashMap40 = hashMap44;
                            hashMap39 = hashMap39;
                            sparseArray = sparseArray;
                            ceil = i16;
                        }
                        return;
                    }
                    i3 = 0;
                    if (z21.a) {
                    }
                    if (i3 == 0) {
                    }
                }
            });
        }
    }

    public final void G(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
        ArrayList arrayList2;
        int indexOf;
        int indexOf2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            arrayList2 = this.x;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() > 0) {
                zzb zzbVar = new zzb();
                zzbVar.user_id = l.longValue();
                arrayList3.add(zzbVar);
                if (!arrayList2.isEmpty() && (indexOf = arrayList2.indexOf(Long.valueOf(-l.longValue()))) != -1) {
                    arrayList2.remove(indexOf);
                }
            } else if (l.longValue() < 0) {
                arrayList4.add(Long.valueOf(-l.longValue()));
                if (!arrayList2.isEmpty() && (indexOf2 = arrayList2.indexOf(Long.valueOf(-l.longValue()))) != -1) {
                    arrayList2.remove(indexOf2);
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            if (!arrayList4.isEmpty()) {
                messagesStorage.a.b(new i61(messagesStorage, arrayList4, (byte) 21));
            }
        }
        if (!arrayList3.isEmpty()) {
            getMessagesStorage().i1(arrayList3, false);
        }
        if (this.h && this.r) {
            c(arrayList, concurrentHashMap, arrayList3, arrayList4);
            return;
        }
        arrayList2.addAll(arrayList);
        if (z21.a) {
            ug4.b("delay update - contacts add = " + arrayList3.size() + " delete = " + arrayList4.size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x053e A[Catch: all -> 0x0555, TRY_LEAVE, TryCatch #10 {all -> 0x0555, blocks: (B:108:0x0539, B:110:0x053e), top: B:107:0x0539 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0543 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HashMap H() {
        Cursor cursor;
        HashMap hashMap;
        boolean z;
        HashMap hashMap2;
        int i;
        HashMap hashMap3;
        ContentResolver contentResolver;
        String str;
        ArrayList arrayList;
        long j;
        int i2;
        int i3;
        int i4;
        Cursor cursor2;
        ContentResolver contentResolver2;
        String str2;
        long j2;
        String substring;
        StringBuilder sb;
        ArrayList arrayList2;
        if (!getUserConfig().Y) {
            if (z21.a) {
                ug4.b("contacts sync disabled");
            }
            return new HashMap();
        }
        if (!w()) {
            if (z21.a) {
                ug4.b("app has no contacts permissions");
            }
            return new HashMap();
        }
        ?? r3 = 1;
        try {
            StringBuilder sb2 = new StringBuilder();
            ContentResolver contentResolver3 = a.b.getContentResolver();
            HashMap hashMap4 = new HashMap();
            ArrayList arrayList3 = new ArrayList();
            Cursor query = contentResolver3.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, t0, null, null, null);
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String str3 = "+";
                if (query != 0) {
                    try {
                        int count = query.getCount();
                        if (count > 0) {
                            hashMap3 = new HashMap(count);
                            i = 1;
                            while (query.moveToNext()) {
                                try {
                                    String string = query.getString(r3);
                                    String string2 = query.getString(5);
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    boolean z2 = string2.indexOf(".sim") != 0 ? r3 : false;
                                    if (!TextUtils.isEmpty(string)) {
                                        String i5 = kh8.i(string, r3);
                                        if (!TextUtils.isEmpty(i5)) {
                                            if (i5.startsWith(str3)) {
                                                try {
                                                    substring = i5.substring(r3);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    cursor = query;
                                                    hashMap = hashMap3;
                                                    z = r3;
                                                    try {
                                                        ug4.g(th, z);
                                                        if (hashMap != null) {
                                                        }
                                                        if (cursor != null) {
                                                        }
                                                        hashMap2 = hashMap;
                                                        if (hashMap2 != null) {
                                                        }
                                                    } finally {
                                                    }
                                                }
                                            } else {
                                                substring = i5;
                                            }
                                            contentResolver2 = contentResolver3;
                                            str2 = str3;
                                            String string3 = query.getString(0);
                                            sb2.setLength(0);
                                            DatabaseUtils.appendEscapedSQLString(sb2, string3);
                                            String sb3 = sb2.toString();
                                            j2 = currentTimeMillis;
                                            gx2 gx2Var = (gx2) hashMap4.get(substring);
                                            if (gx2Var != null) {
                                                if (!gx2Var.d && !string2.equals(gx2Var.c)) {
                                                    sb2.setLength(0);
                                                    DatabaseUtils.appendEscapedSQLString(sb2, gx2Var.b);
                                                    arrayList3.remove(sb2.toString());
                                                    arrayList3.add(sb3);
                                                    gx2Var.b = string3;
                                                    gx2Var.d = z2;
                                                    gx2Var.c = string2;
                                                }
                                                contentResolver3 = contentResolver2;
                                                str3 = str2;
                                                currentTimeMillis = j2;
                                                r3 = 1;
                                            } else {
                                                if (!arrayList3.contains(sb3)) {
                                                    arrayList3.add(sb3);
                                                }
                                                int i6 = query.getInt(2);
                                                gx2 gx2Var2 = (gx2) hashMap3.get(string3);
                                                if (gx2Var2 == null) {
                                                    gx2Var2 = new gx2();
                                                    String string4 = query.getString(4);
                                                    String trim = string4 == null ? "" : string4.trim();
                                                    String str4 = trim;
                                                    if (z(trim)) {
                                                        gx2Var2.i = str4;
                                                        gx2Var2.j = "";
                                                        sb = sb2;
                                                        arrayList2 = arrayList3;
                                                    } else {
                                                        sb = sb2;
                                                        int lastIndexOf = str4.lastIndexOf(32);
                                                        arrayList2 = arrayList3;
                                                        if (lastIndexOf != -1) {
                                                            gx2Var2.i = str4.substring(0, lastIndexOf).trim();
                                                            gx2Var2.j = str4.substring(lastIndexOf + 1).trim();
                                                        } else {
                                                            gx2Var2.i = str4;
                                                            gx2Var2.j = "";
                                                        }
                                                    }
                                                    gx2Var2.c = string2;
                                                    gx2Var2.d = z2;
                                                    gx2Var2.b = string3;
                                                    gx2Var2.a = i;
                                                    hashMap3.put(string3, gx2Var2);
                                                    i++;
                                                } else {
                                                    sb = sb2;
                                                    arrayList2 = arrayList3;
                                                }
                                                gx2Var2.g.add(substring);
                                                gx2Var2.e.add(i5);
                                                gx2Var2.h.add(0);
                                                if (i6 == 0) {
                                                    String string5 = query.getString(3);
                                                    ArrayList arrayList4 = gx2Var2.f;
                                                    if (string5 == null) {
                                                        string5 = fj6.M0(2131746823, null);
                                                    }
                                                    arrayList4.add(string5);
                                                } else if (i6 == 1) {
                                                    gx2Var2.f.add(fj6.M0(2131746825, null));
                                                } else if (i6 == 2) {
                                                    gx2Var2.f.add(fj6.M0(2131746823, null));
                                                } else {
                                                    ArrayList arrayList5 = gx2Var2.f;
                                                    if (i6 == 3) {
                                                        arrayList5.add(fj6.M0(2131746813, null));
                                                    } else if (i6 == 12) {
                                                        arrayList5.add(fj6.M0(2131746824, null));
                                                    } else {
                                                        arrayList5.add(fj6.M0(2131746814, null));
                                                    }
                                                }
                                                hashMap4.put(substring, gx2Var2);
                                                contentResolver3 = contentResolver2;
                                                str3 = str2;
                                                sb2 = sb;
                                                currentTimeMillis = j2;
                                                arrayList3 = arrayList2;
                                                r3 = 1;
                                            }
                                        }
                                    }
                                    contentResolver2 = contentResolver3;
                                    str2 = str3;
                                    j2 = currentTimeMillis;
                                    contentResolver3 = contentResolver2;
                                    str3 = str2;
                                    currentTimeMillis = j2;
                                    r3 = 1;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor = query;
                                    hashMap = hashMap3;
                                    z = true;
                                    ug4.g(th, z);
                                    if (hashMap != null) {
                                    }
                                    if (cursor != null) {
                                    }
                                    hashMap2 = hashMap;
                                    if (hashMap2 != null) {
                                    }
                                }
                            }
                        } else {
                            i = 1;
                            hashMap3 = null;
                        }
                        contentResolver = contentResolver3;
                        str = str3;
                        arrayList = arrayList3;
                        j = currentTimeMillis;
                        i2 = 2;
                        i3 = 3;
                        try {
                            query.close();
                        } catch (Exception unused) {
                        }
                        i4 = i;
                        hashMap2 = hashMap3;
                        cursor2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = query;
                        hashMap = null;
                    }
                } else {
                    contentResolver = contentResolver3;
                    str = "+";
                    arrayList = arrayList3;
                    j = currentTimeMillis;
                    i2 = 2;
                    i3 = 3;
                    cursor2 = query;
                    i4 = 1;
                    hashMap2 = null;
                }
                try {
                    String join = TextUtils.join(",", arrayList);
                    int i7 = i3;
                    int i8 = i2;
                    ContentResolver contentResolver4 = contentResolver;
                    String str5 = str;
                    Cursor query2 = contentResolver4.query(ContactsContract.Data.CONTENT_URI, u0, "lookup IN (" + join + ") AND mimetype = 'vnd.android.cursor.item/name'", null, null);
                    if (query2 != null) {
                        while (query2.moveToNext()) {
                            try {
                                String string6 = query2.getString(0);
                                String string7 = query2.getString(1);
                                String string8 = query2.getString(i8);
                                String string9 = query2.getString(i7);
                                gx2 gx2Var3 = hashMap2 != null ? (gx2) hashMap2.get(string6) : null;
                                if (gx2Var3 != null && !gx2Var3.k) {
                                    if (gx2Var3.d) {
                                        if (string7 != null) {
                                            gx2Var3.i = string7;
                                        } else {
                                            gx2Var3.i = "";
                                        }
                                        if (string8 != null) {
                                            gx2Var3.j = string8;
                                        } else {
                                            gx2Var3.j = "";
                                        }
                                        if (!TextUtils.isEmpty(string9)) {
                                            if (TextUtils.isEmpty(gx2Var3.i)) {
                                                gx2Var3.i = string9;
                                            } else {
                                                gx2Var3.i += " " + string9;
                                            }
                                        }
                                    } else if ((!z(string7) && (gx2Var3.i.contains(string7) || string7.contains(gx2Var3.i))) || (!z(string8) && (gx2Var3.j.contains(string8) || string7.contains(gx2Var3.j)))) {
                                        if (string7 != null) {
                                            gx2Var3.i = string7;
                                        } else {
                                            gx2Var3.i = "";
                                        }
                                        if (!TextUtils.isEmpty(string9)) {
                                            if (TextUtils.isEmpty(gx2Var3.i)) {
                                                gx2Var3.i = string9;
                                            } else {
                                                gx2Var3.i += " " + string9;
                                            }
                                        }
                                        if (string8 != null) {
                                            gx2Var3.j = string8;
                                        } else {
                                            gx2Var3.j = "";
                                        }
                                    }
                                    gx2Var3.k = true;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                hashMap = hashMap2;
                                cursor = query2;
                                z = true;
                                ug4.g(th, z);
                                if (hashMap != null) {
                                }
                                if (cursor != null) {
                                }
                                hashMap2 = hashMap;
                                if (hashMap2 != null) {
                                }
                            }
                        }
                        try {
                            query2.close();
                        } catch (Exception unused2) {
                        }
                        cursor = null;
                    } else {
                        cursor = query2;
                    }
                    try {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("loading contacts 1 query time = ");
                        sb4.append(System.currentTimeMillis() - j);
                        sb4.append(" contactsSize = ");
                        sb4.append(hashMap2 == null ? 0 : hashMap2.size());
                        ug4.b(sb4.toString());
                        long currentTimeMillis2 = System.currentTimeMillis();
                        HashMap hashMap5 = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        Cursor query3 = contentResolver4.query(ContactsContract.Contacts.CONTENT_URI, new String[]{"_id", "lookup", "display_name"}, "has_phone_number = ?", new String[]{"0"}, null);
                        if (query3 != null) {
                            while (query3.moveToNext()) {
                                ix2 ix2Var = new ix2();
                                ix2Var.a = query3.getString(0);
                                ix2Var.b = query3.getString(1);
                                ix2Var.c = query3.getString(i8);
                                if (hashMap2 == null || hashMap2.get(ix2Var.b) == null) {
                                    if (!TextUtils.isEmpty(ix2Var.c)) {
                                        hashMap5.put(ix2Var.a, ix2Var);
                                        arrayList6.add(ix2Var.a);
                                    }
                                }
                            }
                            query3.close();
                        }
                        ug4.b("loading contacts 2 query time = " + (System.currentTimeMillis() - currentTimeMillis2) + " phoneBookConacts size = " + arrayList6.size());
                        long currentTimeMillis3 = System.currentTimeMillis();
                        if (arrayList6.isEmpty()) {
                            cursor2 = cursor;
                        } else {
                            Pattern compile = Pattern.compile(".*(\\+[0-9 \\-]+).*");
                            int i9 = i4;
                            Cursor query4 = contentResolver4.query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "data1", "data2", "data3", "data4"}, "contact_id IN (" + TextUtils.join(", ", arrayList6) + ")", null, null);
                            if (query4 != null) {
                                HashMap hashMap6 = hashMap2;
                                int i10 = i9;
                                while (query4.moveToNext()) {
                                    try {
                                        ix2 ix2Var2 = (ix2) hashMap5.get(query4.getString(0));
                                        if (ix2Var2 != null) {
                                            int i11 = 4;
                                            String[] strArr = {query4.getString(1), query4.getString(2), query4.getString(3), query4.getString(4)};
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= i11) {
                                                    break;
                                                }
                                                String str6 = strArr[i12];
                                                if (str6 != null) {
                                                    Matcher matcher = compile.matcher(str6);
                                                    if (matcher.matches()) {
                                                        ix2Var2.d = matcher.group(1).replace(" ", "").replace("-", "");
                                                    }
                                                    String str7 = ix2Var2.d;
                                                    if (str7 != null) {
                                                        if (str7.startsWith(str5)) {
                                                            str7 = ix2Var2.d.substring(1);
                                                        }
                                                        gx2 gx2Var4 = new gx2();
                                                        gx2Var4.i = ix2Var2.c;
                                                        gx2Var4.j = "";
                                                        int i13 = i10 + 1;
                                                        gx2Var4.a = i10;
                                                        gx2Var4.b = ix2Var2.b;
                                                        gx2Var4.e.add(ix2Var2.d);
                                                        gx2Var4.g.add(str7);
                                                        gx2Var4.h.add(0);
                                                        gx2Var4.f.add(fj6.M0(2131746814, null));
                                                        if (hashMap6 == null) {
                                                            hashMap6 = new HashMap();
                                                        }
                                                        hashMap6.put(ix2Var2.b, gx2Var4);
                                                        i10 = i13;
                                                    }
                                                }
                                                i12++;
                                                i11 = 4;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        cursor = query4;
                                        hashMap = hashMap6;
                                        z = true;
                                        ug4.g(th, z);
                                        if (hashMap != null) {
                                        }
                                        if (cursor != null) {
                                        }
                                        hashMap2 = hashMap;
                                        if (hashMap2 != null) {
                                        }
                                    }
                                }
                                query4.close();
                                cursor2 = query4;
                                hashMap2 = hashMap6;
                            } else {
                                cursor2 = query4;
                            }
                        }
                        ug4.b("loading contacts 3 query time = " + (System.currentTimeMillis() - currentTimeMillis3));
                        if (cursor2 != null) {
                            try {
                                cursor2.close();
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        hashMap = hashMap2;
                        z = true;
                        ug4.g(th, z);
                        if (hashMap != null) {
                            hashMap.clear();
                        }
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                        }
                        hashMap2 = hashMap;
                        if (hashMap2 != null) {
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    cursor = cursor2;
                }
            } catch (Throwable th8) {
                th = th8;
                hashMap = null;
                cursor = query;
            }
        } catch (Throwable th9) {
            th = th9;
            cursor = null;
            hashMap = null;
        }
        return hashMap2 != null ? new HashMap() : hashMap2;
    }

    public final void I() {
        L();
        mk7 messagesController = getMessagesController();
        messagesController.n1.clear();
        messagesController.u1.clear();
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
        edit.putBoolean("needGetStatuses", true).commit();
        getConnectionsManager().sendRequest(new dwd(), new wm(this, edit, (byte) 28));
    }

    public final void J(boolean z) {
        try {
            if (mk7.w1(this.currentAccount).d4.getLong("lastReloadStatusTime", 0L) < System.currentTimeMillis() - 10800000 || z) {
                I();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void K() {
        getConnectionsManager().sendRequest(new iwd(), new bg1((byte) 2));
    }

    public final void L() {
        try {
            mk7.w1(this.currentAccount).d4.edit().putLong("lastReloadStatusTime", System.currentTimeMillis()).commit();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void M(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                this.N = arrayList;
                break;
            case 1:
                this.O = arrayList;
                break;
            case 2:
                this.P = arrayList;
                break;
            case 3:
                this.Q = arrayList;
                break;
            case 4:
                this.R = arrayList;
                break;
            case 5:
                this.U = arrayList;
                break;
            case 6:
                this.V = arrayList;
                break;
            case 7:
                this.W = arrayList;
                break;
            case 8:
                this.X = arrayList;
                break;
            case 9:
                this.S = arrayList;
                break;
            case 11:
                this.Y = arrayList;
                break;
            case 12:
                this.Z = arrayList;
                break;
            case 13:
                this.a0 = arrayList;
                break;
            case 14:
                this.T = arrayList;
                break;
        }
        getNotificationCenter().k(ex7.m0, new Object[0]);
        I();
    }

    public final void N() {
        HashMap hashMap = new HashMap();
        int size = this.i0.size();
        for (int i = 0; i < size; i++) {
            zzb zzbVar = (zzb) this.i0.get(i);
            k2d b2 = getMessagesController().b2(Long.valueOf(zzbVar.user_id));
            if (b2 != null && !TextUtils.isEmpty(b2.phone)) {
                hashMap.put(b2.phone, zzbVar);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c0.entrySet().iterator();
        while (it.hasNext()) {
            gx2 gx2Var = (gx2) ((Map.Entry) it.next()).getValue();
            int i2 = 0;
            while (true) {
                if (i2 >= gx2Var.e.size()) {
                    arrayList.add(gx2Var);
                    break;
                } else if (!hashMap.containsKey((String) gx2Var.g.get(i2)) && ((Integer) gx2Var.h.get(i2)).intValue() != 1) {
                    i2++;
                }
            }
        }
        Collections.sort(arrayList, new jp0(u(), (byte) 2));
        this.e0 = arrayList;
    }

    public final void a(k2d k2dVar) {
        Uri uri;
        if (this.a == null || a.b.checkSelfPermission("android.permission.WRITE_CONTACTS") != 0) {
            return;
        }
        synchronized (this.f) {
            this.d = true;
        }
        ContentResolver contentResolver = a.b.getContentResolver();
        try {
            contentResolver.delete(ContactsContract.RawContacts.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", this.a.name).appendQueryParameter("account_type", this.a.type).build(), "sync2 = " + k2dVar.id, null);
        } catch (Exception unused) {
        }
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        b(arrayList, k2dVar);
        try {
            ContentProviderResult[] applyBatch = contentResolver.applyBatch("com.android.contacts", arrayList);
            if (applyBatch != null && applyBatch.length > 0 && (uri = applyBatch[0].uri) != null) {
                Long.parseLong(uri.getLastPathSegment());
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        synchronized (this.f) {
            this.d = false;
        }
    }

    public final void b(ArrayList arrayList, k2d k2dVar) {
        String str;
        if (k2dVar == null) {
            return;
        }
        int size = arrayList.size();
        ContentProviderOperation.Builder newInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
        newInsert.withValue("account_name", this.a.name);
        newInsert.withValue("account_type", this.a.type);
        newInsert.withValue("sync1", TextUtils.isEmpty(k2dVar.phone) ? "" : k2dVar.phone);
        newInsert.withValue("sync2", Long.valueOf(k2dVar.id));
        arrayList.add(newInsert.build());
        Uri uri = ContactsContract.Data.CONTENT_URI;
        ContentProviderOperation.Builder newInsert2 = ContentProviderOperation.newInsert(uri);
        newInsert2.withValueBackReference("raw_contact_id", size);
        newInsert2.withValue("mimetype", "vnd.android.cursor.item/name");
        newInsert2.withValue("data2", k2dVar.first_name);
        newInsert2.withValue("data3", k2dVar.last_name);
        arrayList.add(newInsert2.build());
        if (TextUtils.isEmpty(k2dVar.phone)) {
            str = m(0, k2dVar.first_name, k2dVar.last_name);
        } else {
            str = "+" + k2dVar.phone;
        }
        ContentProviderOperation.Builder newInsert3 = ContentProviderOperation.newInsert(uri);
        newInsert3.withValueBackReference("raw_contact_id", size);
        newInsert3.withValue("mimetype", "vnd.android.cursor.item/vnd.org.telegram.messenger.android.profile");
        newInsert3.withValue("data1", Long.valueOf(k2dVar.id));
        newInsert3.withValue("data2", "Telegram Profile");
        newInsert3.withValue("data3", fj6.a0("ContactShortcutMessage", null, 2131751709, str));
        newInsert3.withValue("data4", Long.valueOf(k2dVar.id));
        arrayList.add(newInsert3.build());
        ContentProviderOperation.Builder newInsert4 = ContentProviderOperation.newInsert(uri);
        newInsert4.withValueBackReference("raw_contact_id", size);
        newInsert4.withValue("mimetype", "vnd.android.cursor.item/vnd.org.telegram.messenger.android.call");
        String str2 = str;
        newInsert4.withValue("data1", Long.valueOf(k2dVar.id));
        newInsert4.withValue("data2", "Telegram Voice Call");
        newInsert4.withValue("data3", fj6.a0("ContactShortcutVoiceCall", null, 2131751707, str2));
        newInsert4.withValue("data4", Long.valueOf(k2dVar.id));
        arrayList.add(newInsert4.build());
        ContentProviderOperation.Builder newInsert5 = ContentProviderOperation.newInsert(uri);
        newInsert5.withValueBackReference("raw_contact_id", size);
        newInsert5.withValue("mimetype", "vnd.android.cursor.item/vnd.org.telegram.messenger.android.call.video");
        newInsert5.withValue("data1", Long.valueOf(k2dVar.id));
        newInsert5.withValue("data2", "Telegram Video Call");
        newInsert5.withValue("data3", fj6.a0("ContactShortcutVideoCall", null, 2131751708, str2));
        newInsert5.withValue("data4", Long.valueOf(k2dVar.id));
        arrayList.add(newInsert5.build());
    }

    public final void c(ArrayList arrayList, ConcurrentHashMap concurrentHashMap, ArrayList arrayList2, ArrayList arrayList3) {
        ArrayList arrayList4;
        ArrayList arrayList5;
        int indexOf;
        int indexOf2;
        if (arrayList2 == null || arrayList3 == null) {
            arrayList4 = new ArrayList();
            arrayList5 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                if (l.longValue() > 0) {
                    zzb zzbVar = new zzb();
                    zzbVar.user_id = l.longValue();
                    arrayList4.add(zzbVar);
                } else if (l.longValue() < 0) {
                    arrayList5.add(Long.valueOf(-l.longValue()));
                }
            }
        } else {
            arrayList4 = arrayList2;
            arrayList5 = arrayList3;
        }
        if (z21.a) {
            ug4.b("process update - contacts add = " + arrayList4.size() + " delete = " + arrayList5.size());
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            zzb zzbVar2 = (zzb) arrayList4.get(i2);
            k2d k2dVar = concurrentHashMap != null ? (k2d) concurrentHashMap.get(Long.valueOf(zzbVar2.user_id)) : null;
            if (k2dVar == null) {
                k2dVar = getMessagesController().b2(Long.valueOf(zzbVar2.user_id));
            } else {
                getMessagesController().n4(k2dVar, true, false);
            }
            if (k2dVar == null || TextUtils.isEmpty(k2dVar.phone)) {
                z = true;
            } else {
                gx2 gx2Var = (gx2) this.d0.get(k2dVar.phone);
                if (gx2Var != null && (indexOf2 = gx2Var.g.indexOf(k2dVar.phone)) != -1) {
                    gx2Var.h.set(indexOf2, 0);
                }
                if (sb.length() != 0) {
                    sb.append(",");
                }
                sb.append(k2dVar.phone);
            }
        }
        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
            Long l2 = (Long) arrayList5.get(i3);
            Utilities.h.b(new ac2(this, l2, (byte) 27));
            k2d k2dVar2 = concurrentHashMap != null ? (k2d) concurrentHashMap.get(l2) : null;
            if (k2dVar2 == null) {
                k2dVar2 = getMessagesController().b2(l2);
            } else {
                getMessagesController().n4(k2dVar2, true, false);
            }
            if (k2dVar2 == null) {
                z = true;
            } else if (!TextUtils.isEmpty(k2dVar2.phone)) {
                gx2 gx2Var2 = (gx2) this.d0.get(k2dVar2.phone);
                if (gx2Var2 != null && (indexOf = gx2Var2.g.indexOf(k2dVar2.phone)) != -1) {
                    gx2Var2.h.set(indexOf, 1);
                }
                if (sb2.length() != 0) {
                    sb2.append(",");
                }
                sb2.append(k2dVar2.phone);
            }
        }
        if (sb.length() != 0 || sb2.length() != 0) {
            getMessagesStorage().e(sb.toString(), sb2.toString());
        }
        if (z) {
            Utilities.d.b(new nw2(this, (byte) 2));
        } else {
            nm.h3(new ip1((Object) this, (Object) arrayList4, (Object) arrayList5, (byte) 28));
        }
    }

    public final void d(boolean z) {
        Collator u = u();
        byte b = 0;
        if (z) {
            Collections.sort(this.i0, new uw2(this, u, b));
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            byte b2 = 1;
            if (i >= this.i0.size()) {
                Collections.sort(arrayList, new jp0(u, b2));
                this.k0 = hashMap;
                this.l0 = arrayList;
                return;
            }
            zzb zzbVar = (zzb) this.i0.get(i);
            k2d b22 = getMessagesController().b2(Long.valueOf(zzbVar.user_id));
            if (b22 != null) {
                String k = faf.k(b22, true);
                if (k.length() > 1) {
                    k = k.substring(0, 1);
                }
                String upperCase = k.length() == 0 ? "#" : k.toUpperCase();
                String str = (String) this.I.get(upperCase);
                if (str != null) {
                    upperCase = str;
                }
                ArrayList arrayList2 = (ArrayList) hashMap.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    hashMap.put(upperCase, arrayList2);
                    arrayList.add(upperCase);
                }
                arrayList2.add(zzbVar);
            }
            i++;
        }
    }

    public final boolean e() {
        boolean z = false;
        try {
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (!w()) {
            return false;
        }
        try {
            Cursor query = a.b.getContentResolver().query(ContactsContract.RawContacts.CONTENT_URI, new String[]{"version"}, null, null, null);
            if (query != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (query.moveToNext()) {
                        sb.append(query.getString(query.getColumnIndex("version")));
                    }
                    String sb2 = sb.toString();
                    if (this.w.length() != 0 && !this.w.equals(sb2)) {
                        z = true;
                    }
                    this.w = sb2;
                } finally {
                }
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        return z;
    }

    public final void f() {
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).d4;
        this.y = sharedPreferences.getString("invitelink", null);
        int i = sharedPreferences.getInt("invitelinktime", 0);
        if (this.H) {
            return;
        }
        if (this.y == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            this.H = true;
            getConnectionsManager().sendRequest(new cnd((byte) 24), new mw2(this, (byte) 1), 2);
        }
    }

    public final void g(long j, String str, String str2) {
        Cursor cursor;
        int parseInt;
        Cursor cursor2;
        if (w()) {
            try {
                ContentResolver contentResolver = a.b.getContentResolver();
                ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
                Uri build = ContactsContract.Groups.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").build();
                Uri build2 = ContactsContract.RawContacts.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").build();
                Account account = this.a;
                Cursor query = contentResolver.query(build, new String[]{"_id"}, "title=? AND account_type=? AND account_name=?", new String[]{"TelegramConnectionService", account.type, account.name}, null);
                if (query == null || !query.moveToFirst()) {
                    ContentValues contentValues = new ContentValues();
                    cursor = query;
                    contentValues.put("account_type", this.a.type);
                    contentValues.put("account_name", this.a.name);
                    contentValues.put("group_visible", (Integer) 0);
                    contentValues.put("group_is_read_only", (Integer) 1);
                    contentValues.put("title", "TelegramConnectionService");
                    parseInt = Integer.parseInt(contentResolver.insert(build, contentValues).getLastPathSegment());
                } else {
                    parseInt = query.getInt(0);
                    cursor = query;
                }
                if (cursor != null) {
                    cursor.close();
                }
                Uri uri = ContactsContract.Data.CONTENT_URI;
                Cursor query2 = contentResolver.query(uri, new String[]{"raw_contact_id"}, "mimetype=? AND data1=?", new String[]{"vnd.android.cursor.item/group_membership", parseInt + ""}, null);
                int size = arrayList.size();
                int i = parseInt;
                if (query2 == null || !query2.moveToFirst()) {
                    cursor2 = query2;
                    arrayList.add(ContentProviderOperation.newInsert(build2).withValue("account_type", this.a.type).withValue("account_name", this.a.name).withValue("raw_contact_is_read_only", 1).withValue("aggregation_mode", 3).build());
                    arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", size).withValue("mimetype", "vnd.android.cursor.item/name").withValue("data2", str).withValue("data3", str2).build());
                    arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", size).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", "+99084" + j).build());
                    arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", size).withValue("mimetype", "vnd.android.cursor.item/group_membership").withValue("data1", Integer.valueOf(i)).build());
                } else {
                    int i2 = query2.getInt(0);
                    cursor2 = query2;
                    arrayList.add(ContentProviderOperation.newUpdate(build2).withSelection("_id=?", new String[]{i2 + ""}).withValue("deleted", 0).build());
                    ContentProviderOperation.Builder withSelection = ContentProviderOperation.newUpdate(uri).withSelection("raw_contact_id=? AND mimetype=?", new String[]{i2 + "", "vnd.android.cursor.item/phone_v2"});
                    StringBuilder sb = new StringBuilder("+99084");
                    sb.append(j);
                    arrayList.add(withSelection.withValue("data1", sb.toString()).build());
                    arrayList.add(ContentProviderOperation.newUpdate(uri).withSelection("raw_contact_id=? AND mimetype=?", new String[]{i2 + "", "vnd.android.cursor.item/name"}).withValue("data2", str).withValue("data3", str2).build());
                }
                if (cursor2 != null) {
                    cursor2.close();
                }
                contentResolver.applyBatch("com.android.contacts", arrayList);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void h() {
        if (w()) {
            try {
                ContentResolver contentResolver = a.b.getContentResolver();
                Account account = this.a;
                Cursor query = contentResolver.query(ContactsContract.Groups.CONTENT_URI, new String[]{"_id"}, "title=? AND account_type=? AND account_name=?", new String[]{"TelegramConnectionService", account.type, account.name}, null);
                if (query != null) {
                    if (!query.moveToFirst()) {
                        query.close();
                        return;
                    }
                    int i = query.getInt(0);
                    query.close();
                    Cursor query2 = contentResolver.query(ContactsContract.Data.CONTENT_URI, new String[]{"raw_contact_id"}, "mimetype=? AND data1=?", new String[]{"vnd.android.cursor.item/group_membership", i + ""}, null);
                    if (query2 != null) {
                        if (!query2.moveToFirst()) {
                            query2.close();
                            return;
                        }
                        int i2 = query2.getInt(0);
                        query2.close();
                        contentResolver.delete(ContactsContract.RawContacts.CONTENT_URI, "_id=?", new String[]{i2 + ""});
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void i(ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        xvd xvdVar = new xvd();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k2d k2dVar = (k2d) arrayList.get(i);
            xfb S1 = getMessagesController().S1();
            long j = k2dVar.id;
            int i2 = S1.a;
            ArrayList arrayList3 = S1.h;
            ArrayList arrayList4 = S1.g;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList4.size()) {
                    break;
                }
                if (gj3.n(((flc) arrayList4.get(i3)).peer) == j) {
                    arrayList4.remove(i3);
                    break;
                }
                i3++;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList3.size()) {
                    break;
                }
                if (gj3.n(((flc) arrayList3.get(i4)).peer) == j) {
                    arrayList3.remove(i4);
                    break;
                }
                i4++;
            }
            igb igbVar = S1.k;
            igbVar.b.a.b(new xy9(igbVar, j, (byte) 8));
            mk7.w1(i2).B();
            ex7.f(i2).k(ex7.E5, new Object[0]);
            sbc u1 = getMessagesController().u1(k2dVar);
            k2dVar.contact = false;
            arrayList2.add(Long.valueOf(k2dVar.id));
            xvdVar.id.add(u1);
        }
        getConnectionsManager().sendRequest(xvdVar, new ci2(this, arrayList2, arrayList, z, ((k2d) arrayList.get(0)).first_name));
    }

    public final void j(long j) {
        if (w()) {
            synchronized (this.f) {
                this.d = true;
            }
            try {
                a.b.getContentResolver().delete(ContactsContract.RawContacts.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", this.a.name).appendQueryParameter("account_type", this.a.type).build(), "sync2 = " + j, null);
            } catch (Exception e) {
                ug4.g(e, false);
            }
            synchronized (this.f) {
                this.d = false;
            }
        }
    }

    public final void k(ContentResolver contentResolver, Account account, ArrayList arrayList, sp6 sp6Var, sp6 sp6Var2) {
        synchronized (this.f) {
            this.d = true;
        }
        try {
            Uri build = ContactsContract.RawContacts.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").build();
            if (arrayList.size() > (sp6Var.m() << 1) + 500) {
                contentResolver.delete(build, "account_type=? AND account_name=? AND sync2 IS NOT NULL", new String[]{account.type, account.name});
                for (int i = 0; i < sp6Var.m(); i++) {
                    long j = sp6Var.j(i);
                    if (((Long) sp6Var.n(i)).equals(sp6Var2.f(j))) {
                        sp6Var2.l(j);
                    }
                }
            } else {
                StringBuilder sb = new StringBuilder();
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    if (sb.length() != 0) {
                        sb.append(',');
                    }
                    sb.append(arrayList.get(i2));
                    int i3 = i2 + 1;
                    if (i3 % 500 == 0 || i2 == arrayList.size() - 1) {
                        contentResolver.delete(build, "_id IN (" + ((Object) sb) + ")", null);
                        sb.setLength(0);
                    }
                    i2 = i3;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        synchronized (this.f) {
            this.d = false;
        }
    }

    public final void l() {
        Utilities.e.b(new nw2(this, (byte) 1));
    }

    public final String s(int i) {
        String str = this.y;
        if (str == null) {
            str = "https://telegram.org/dl";
        }
        if (i <= 1) {
            return fj6.a0(null, null, 2131748758, str);
        }
        try {
            return String.format(fj6.J0(i, "InviteTextNum"), Integer.valueOf(i), str);
        } catch (Exception unused) {
            return fj6.a0(null, null, 2131748758, str);
        }
    }

    public final boolean t(int i) {
        return this.M[i] != 2;
    }

    public final ArrayList v(int i) {
        switch (i) {
            case 0:
                return this.N;
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.U;
            case 6:
                return this.V;
            case 7:
                return this.W;
            case 8:
                return this.X;
            case 9:
                return this.S;
            case 10:
            default:
                return null;
            case 11:
                return this.Y;
            case 12:
                return this.Z;
            case 13:
                return this.a0;
            case 14:
                return this.T;
        }
    }

    public final boolean x(long j) {
        return this.j0.get(Long.valueOf(j)) != null;
    }

    public final boolean y() {
        boolean z;
        synchronized (this.c) {
            z = this.b;
        }
        return z;
    }
}
