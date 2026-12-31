// default package

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.LruCache;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.OpenAttachedMenuBotReceiver;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cw6 extends jh0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile cw6[] c2 = new cw6[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final ic6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public TLRPC.Document C0;
    public final bm6 C1;
    public final pq9 D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final bm6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public gkd H;
    public final long[] H0;
    public boolean H1;
    public boolean I;
    public final ArrayList[] I0;
    public final ArrayList I1;
    public int J;
    public final Long[] J0;
    public final ArrayList J1;
    public final ArrayList[] K;
    public final boolean[] K0;
    public final ArrayList K1;
    public final bm6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final bm6 M;
    public final HashSet M0;
    public boolean M1;
    public final bm6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public pwb P1;
    public final bm6 Q;
    public int Q0;
    public pwb Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public pwb R1;
    public dpd S;
    public long S0;
    public pwb S1;
    public dpd T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public p99 U0;
    public final bm6 U1;
    public final bm6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final bm6 X;
    public s8d X0;
    public final Runnable[] Y;
    public iqb Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public ukb b;
    public final long[] b0;
    public final boolean[] b1;
    public boolean c;
    public final int[] c0;
    public final ArrayList c1;
    public boolean d;
    public final HashMap d0;
    public final ArrayList d1;
    public int e;
    public final HashMap e0;
    public ArrayList e1;
    public int f;
    public final int[] f0;
    public final SparseArray[] f1;
    public bm6 g0;
    public final ArrayList g1;
    public final ArrayList h;
    public HashMap h0;
    public String h1;
    public HashMap i0;
    public int i1;
    public final ArrayList[] j0;
    public boolean j1;
    public final boolean[] k0;
    public boolean k1;
    public final boolean[] l0;
    public boolean l1;
    public ArrayList m0;
    public ArrayList m1;
    public final ArrayList n;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public ArrayList o1;
    public boolean p0;
    public ArrayList p1;
    public boolean q0;
    public boolean q1;
    public final HashMap r;
    public boolean r0;
    public boolean r1;
    public String s;
    public boolean s0;
    public final HashMap s1;
    public final long[] t0;
    public final bm6 t1;
    public final int[] u0;
    public final bm6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final bm6 w1;
    public int x;
    public final bm6[] x0;
    public final bm6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final bm6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new ic6((byte) 9);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public cw6(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        this.b = new ukb();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        boolean z2 = false;
        byte b = 1;
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new bm6[]{new bm6(), new bm6(), new bm6(), new bm6(), new bm6(), new bm6()};
        this.M = new bm6();
        this.N = new bm6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new bm6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new bm6();
        this.W = new HashSet();
        this.X = new bm6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new bm6();
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.j0 = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
        byte b3 = 9;
        this.k0 = new boolean[9];
        this.l0 = new boolean[9];
        this.m0 = new ArrayList();
        this.t0 = new long[2];
        this.u0 = new int[2];
        this.w0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.x0 = new bm6[]{new bm6(), new bm6()};
        this.y0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.z0 = new ArrayList[]{new ArrayList(), new ArrayList()};
        this.A0 = new boolean[2];
        this.B0 = new boolean[2];
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.H0 = new long[4];
        this.I0 = new ArrayList[4];
        this.J0 = new Long[4];
        this.K0 = new boolean[4];
        this.L0 = new boolean[4];
        this.M0 = new HashSet();
        this.O0 = new HashMap();
        this.a1 = new int[]{0, 0};
        this.b1 = new boolean[]{false, false};
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.g1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.s1 = new HashMap();
        this.t1 = new bm6();
        this.u1 = new bm6();
        this.w1 = new bm6();
        this.x1 = new bm6();
        this.y1 = new bm6();
        this.B1 = new HashMap();
        this.C1 = new bm6();
        this.D1 = new HashMap();
        this.E1 = new bm6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new bm6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = vp1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
            this.z1 = l;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
            try {
                key = entry.getKey();
                longValue = Utilities.B(key).longValue();
                serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
            } catch (Exception unused) {
            }
            if (key.startsWith("r_")) {
                z = false;
            } else {
                z = key.startsWith("rt_");
                if (!z) {
                    svb TLdeserialize = svb.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        bm6 bm6Var = (bm6) this.x1.f(longValue);
                        if (bm6Var == null) {
                            bm6Var = new bm6();
                            this.x1.k(longValue, bm6Var);
                        }
                        bm6Var.k(key.startsWith("t_") ? Utilities.B(key.substring(key.lastIndexOf(95) + 1)).longValue() : 0L, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            }
            fac TLdeserialize2 = fac.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                kvd.b(TLdeserialize2, serializedData, getUserConfig().n);
                bm6 bm6Var2 = (bm6) this.y1.f(longValue);
                if (bm6Var2 == null) {
                    bm6Var2 = new bm6();
                    this.y1.k(longValue, bm6Var2);
                }
                bm6Var2.k(z ? Utilities.A(key.substring(key.lastIndexOf(95) + 1)).intValue() : 0, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new ru6(this, arrayList, b));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = vp1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ve2(e14.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.w(l2.getString("theme_" + i4, "")));
            try {
                e14 c = e14.c(this.currentAccount, c1d.a(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new ve2(c));
                }
                gf2.s.b(new kv4(this, arrayList2, z2, b3));
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new pq9(this.currentAccount);
        this.e = getMessagesController().d4.getInt("menuBotsUpdateDate", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean B(int i, ArrayList arrayList, boolean z) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                fec fecVar = (fec) arrayList.get(i3);
                int i4 = fecVar.offset;
                if (z) {
                    if (i4 >= i) {
                        continue;
                    }
                    if (i4 + fecVar.length <= i) {
                        return true;
                    }
                } else {
                    if (i4 > i) {
                        continue;
                    }
                    if (i4 + fecVar.length <= i) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean B0(kzb kzbVar) {
        if (kzbVar != null) {
            return kzbVar.tone == null && TextUtils.isEmpty(kzbVar.to_lang) && !kzbVar.emojify;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            String n = zo6.n(j, i == 0 ? "sdid_" : "bdid_");
            List l = bna.l(a.b, 4);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((wma) l.get(i3)).b.equals(n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, qte qteVar, qte qteVar2, boolean z) {
        qte qteVar3 = new qte(qteVar);
        if (qteVar2 != null) {
            if (z) {
                qteVar3.c(qteVar2);
            } else {
                qteVar3.a = qteVar2.a;
                qteVar3.d = qteVar2.d;
            }
        }
        if (characterStyle instanceof rte) {
            return new rte(qteVar3, 0);
        }
        if (characterStyle instanceof gff) {
            return new gff(((gff) characterStyle).getURL(), qteVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            fec fecVar = (fec) arrayList.get(i);
            fec fecVar2 = (fec) arrayList2.get(i);
            if (fecVar.getClass() != fecVar2.getClass() || fecVar.offset != fecVar2.offset || fecVar.length != fecVar2.length || !TextUtils.equals(fecVar.url, fecVar2.url) || !TextUtils.equals(fecVar.language, fecVar2.language) || (((fecVar instanceof gec) && ((gec) fecVar).user_id != ((gec) fecVar2).user_id) || (((fecVar instanceof wec) && ((wec) fecVar).user_id != ((wec) fecVar2).user_id) || ((fecVar instanceof nec) && ((nec) fecVar).document_id != ((nec) fecVar2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void P1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            fac facVar = (fac) arrayList.get(i);
            if (facVar == null || (facVar instanceof uhc) || (facVar.action instanceof bcc)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList X0(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        if (i > 0) {
            for (int i3 = 0; i3 < i; i3++) {
                SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("object_" + i3, "")));
                try {
                    arrayList.add(qqc.a(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        }
        return arrayList;
    }

    public static void X1(SharedPreferences sharedPreferences, long j, ArrayList arrayList) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", arrayList.size());
        edit.putLong("hash", j);
        for (int i = 0; i < arrayList.size(); i++) {
            TLObject tLObject = (TLObject) arrayList.get(i);
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            edit.putString("object_" + i, Utilities.f(serializedData.toByteArray()));
        }
        edit.apply();
    }

    public static void a(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        if (arrayList != null) {
            Spannable spannable = (Spannable) charSequence;
            for (pn pnVar : (pn[]) spannable.getSpans(0, spannable.length(), pn.class)) {
                if (pnVar != null) {
                    spannable.removeSpan(pnVar);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                fec fecVar = (fec) arrayList.get(i);
                if (fecVar instanceof nec) {
                    nec necVar = (nec) fecVar;
                    int i3 = fecVar.offset;
                    int i4 = fecVar.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        spannable.setSpan(necVar.document != null ? new pn(necVar.document, fontMetricsInt) : new pn(necVar.document_id, fontMetricsInt), i3, i4, 33);
                    }
                }
            }
        }
    }

    public static a7c c0(rzc rzcVar) {
        if (rzcVar == null) {
            return null;
        }
        a7c a7cVar = new a7c();
        a7cVar.id = rzcVar.id;
        a7cVar.access_hash = rzcVar.access_hash;
        return a7cVar;
    }

    public static r6c d0(TLRPC.Document document, String str) {
        r6c r6cVar = new r6c();
        d1c d1cVar = new d1c((byte) 0);
        r6cVar.document = d1cVar;
        d1cVar.id = document.id;
        d1cVar.access_hash = document.access_hash;
        d1cVar.file_reference = document.file_reference;
        r6cVar.emoji = str;
        return r6cVar;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            zec zecVar = new zec();
            zecVar.offset = i3;
            zecVar.length = i4 - i3;
            arrayList.add(zecVar);
        }
        if ((i & 1) != 0) {
            jec jecVar = new jec();
            jecVar.offset = i3;
            jecVar.length = i4 - i3;
            arrayList.add(jecVar);
        }
        if ((i & 2) != 0) {
            uec uecVar = new uec();
            uecVar.offset = i3;
            uecVar.length = i4 - i3;
            arrayList.add(uecVar);
        }
        if ((i & 4) != 0) {
            mec mecVar = new mec();
            mecVar.offset = i3;
            mecVar.length = i4 - i3;
            arrayList.add(mecVar);
        }
        if ((i & 8) != 0) {
            afc afcVar = new afc();
            afcVar.offset = i3;
            afcVar.length = i4 - i3;
            arrayList.add(afcVar);
        }
        if ((i & 16) != 0) {
            dfc dfcVar = new dfc();
            dfcVar.offset = i3;
            dfcVar.length = i4 - i3;
            arrayList.add(dfcVar);
        }
    }

    public static cw6 e0(int i) {
        cw6 cw6Var;
        cw6 cw6Var2 = c2[i];
        if (cw6Var2 != null) {
            return cw6Var2;
        }
        synchronized (d2) {
            cw6Var = c2[i];
            if (cw6Var == null) {
                cw6[] cw6VarArr = c2;
                cw6 cw6Var3 = new cw6(i);
                cw6VarArr[i] = cw6Var3;
                cw6Var = cw6Var3;
            }
        }
        return cw6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(rte rteVar, int i, int i3, Spannable spannable, boolean z) {
        qte qteVar;
        int i4;
        try {
            int i5 = i;
            int i6 = i3;
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(i5, i6, CharacterStyle.class);
            if (characterStyleArr != null && characterStyleArr.length > 0) {
                int i7 = 0;
                int i8 = 0;
                while (i8 < characterStyleArr.length) {
                    CharacterStyle characterStyle = characterStyleArr[i8];
                    qte qteVar2 = rteVar != null ? rteVar.b : new qte();
                    if (characterStyle instanceof rte) {
                        qteVar = ((rte) characterStyle).b;
                    } else if (characterStyle instanceof gff) {
                        qteVar = ((gff) characterStyle).a;
                        if (qteVar == null) {
                            qteVar = new qte();
                        }
                    } else {
                        i8++;
                        i7 = 0;
                    }
                    if (qteVar != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i5) {
                            if (spanStart != i5) {
                                spannable.setSpan(M(characterStyle, qteVar, null, z), spanStart, i5, 33);
                            }
                            if (spanEnd > i5) {
                                if (rteVar != null) {
                                    spannable.setSpan(M(characterStyle, qteVar, qteVar2, z), i5, Math.min(spanEnd, i6), 33);
                                }
                                i4 = spanEnd;
                                if (spanEnd >= i6) {
                                    if (spanEnd != i6) {
                                        spannable.setSpan(M(characterStyle, qteVar, null, z), i6, spanEnd, 33);
                                    }
                                    if (i6 > spanStart && spanEnd <= i5) {
                                        if (rteVar != null) {
                                            spannable.setSpan(M(characterStyle, qteVar, qteVar2, z), spanStart, Math.min(spanEnd, i6), 33);
                                        }
                                        i5 = i4;
                                        i6 = spanStart;
                                    }
                                }
                                i5 = i4;
                            }
                        } else if (i6 > spanEnd) {
                            spannable.setSpan(M(characterStyle, qteVar, qteVar2, z), spanStart, spanEnd, 33);
                            if (rteVar != null) {
                                spannable.setSpan(new rte(new qte(qteVar2), i7), spanEnd, i6, 33);
                            }
                            i6 = spanStart;
                        }
                        i4 = i5;
                        if (spanEnd >= i6) {
                        }
                        i5 = i4;
                    }
                    i8++;
                    i7 = 0;
                }
            }
            if (rteVar == null || i5 >= i6 || i5 >= spannable.length()) {
                return;
            }
            spannable.setSpan(rteVar, i5, Math.min(spannable.length(), i6), 33);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public static void g(z77 z77Var, Spannable spannable) {
        j(z77Var.k.entities, z77Var.v, spannable, -1);
    }

    public static void h(svb svbVar, SpannableString spannableString) {
        j(svbVar.entities, svbVar.message, spannableString, ws7.m4);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        return charSequence instanceof SpannableStringBuilder ? charSequence.subSequence(i, i3) : charSequence instanceof SpannedString ? ((SpannedString) charSequence).subSequence(i, i3) : TextUtils.substring(charSequence, i, i3);
    }

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        j(arrayList, charSequence, spannable, -1);
    }

    public static int i0(fac facVar) {
        if (facVar == null) {
            return -1;
        }
        mfc s1 = z77.s1(facVar);
        if (s1 instanceof hgc) {
            return 8;
        }
        if (s1 instanceof fgc) {
            return 0;
        }
        if (!(s1 instanceof rfc)) {
            if (!facVar.entities.isEmpty()) {
                for (int i = 0; i < facVar.entities.size(); i++) {
                    fec fecVar = facVar.entities.get(i);
                    if ((fecVar instanceof ffc) || (fecVar instanceof bfc) || (fecVar instanceof rec)) {
                        return 3;
                    }
                }
            }
            return -1;
        }
        TLRPC.Document document = s1.document;
        if (document == null) {
            return -1;
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (int i3 = 0; i3 < document.attributes.size(); i3++) {
            jvb jvbVar = document.attributes.get(i3);
            if (jvbVar instanceof qvb) {
                z = jvbVar.round_message;
                z3 = !z;
                z2 = z;
            } else if (jvbVar instanceof kvb) {
                z4 = true;
            } else if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                z = jvbVar.voice;
                z6 = !z;
            } else if (jvbVar instanceof pvb) {
                z5 = true;
            }
        }
        if (z || z2) {
            return 2;
        }
        if (z3 && !z4 && !z5) {
            return 0;
        }
        if (z5) {
            return -1;
        }
        if (z4) {
            return 5;
        }
        return z6 ? 4 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(ArrayList arrayList, CharSequence charSequence, Spannable spannable, int i) {
        int i3;
        ArrayList arrayList2;
        ArrayList v0;
        int i4;
        int i5;
        int i6;
        int i7;
        for (rte rteVar : (rte[]) spannable.getSpans(0, spannable.length(), rte.class)) {
            spannable.removeSpan(rteVar);
        }
        int i8 = 1;
        int i9 = 100;
        if (arrayList == null || arrayList.size() <= 100) {
            if (arrayList == null || arrayList.isEmpty() || charSequence == null || charSequence.length() == 0 || arrayList.size() > 1000) {
                i3 = 1;
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    fec fecVar = (fec) arrayList.get(i10);
                    if (fecVar != null) {
                        arrayList3.add(fecVar);
                    }
                }
                Collections.sort(arrayList3, new ic6((byte) 14));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        fec fecVar2 = (fec) arrayList3.get(i11);
                        if (fecVar2.length <= 0 || (i6 = fecVar2.offset) < 0 || i6 >= charSequence.length() || (fecVar2 instanceof nec)) {
                            i3 = i8;
                            i5 = i9;
                        } else {
                            qte qteVar = new qte();
                            int i13 = fecVar2.offset;
                            qteVar.b = i13;
                            qteVar.c = Math.min(fecVar2.length, charSequence.length() - qteVar.b) + i13;
                            if (fecVar2 instanceof zec) {
                                i7 = 256;
                                qteVar.a = 256;
                            } else if (fecVar2 instanceof afc) {
                                i7 = 8;
                                qteVar.a = 8;
                            } else if (fecVar2 instanceof dfc) {
                                i7 = 16;
                                qteVar.a = 16;
                            } else if (fecVar2 instanceof jec) {
                                qteVar.a = i8;
                                i7 = i8;
                            } else if (fecVar2 instanceof uec) {
                                i7 = 2;
                                qteVar.a = 2;
                            } else if ((fecVar2 instanceof mec) || (fecVar2 instanceof yec)) {
                                i7 = 4;
                                qteVar.a = 4;
                            } else {
                                if (fecVar2 instanceof wec) {
                                    qteVar.a = 64;
                                    qteVar.d = fecVar2;
                                } else if (fecVar2 instanceof gec) {
                                    qteVar.a = 64;
                                    qteVar.d = fecVar2;
                                } else {
                                    i7 = 128;
                                    qteVar.a = 128;
                                    qteVar.d = fecVar2;
                                }
                                i7 = 64;
                            }
                            if (fecVar2 instanceof bfc) {
                                i7 |= 1024;
                                qteVar.a = i7;
                            }
                            qteVar.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size3) {
                                    i3 = i8;
                                    if (qteVar.b < qteVar.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        } else {
                                            arrayList4.add(qteVar);
                                        }
                                    } else {
                                        i5 = 100;
                                    }
                                } else {
                                    i12++;
                                    if (i12 > 10000) {
                                        i3 = i8;
                                        break loop3;
                                    }
                                    qte qteVar2 = (qte) arrayList4.get(i14);
                                    int i15 = qteVar.b;
                                    i3 = i8;
                                    int i16 = qteVar2.b;
                                    if (i15 > i16) {
                                        int i17 = qteVar2.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (qteVar.c >= i17) {
                                            if (arrayList4.size() >= i9) {
                                                break loop3;
                                            }
                                            qte qteVar3 = new qte(qteVar);
                                            qteVar3.c(qteVar2);
                                            qteVar3.c = qteVar2.c;
                                            i14++;
                                            arrayList4.add(i14, qteVar3);
                                            size3++;
                                            int i18 = qteVar.b;
                                            qteVar.b = qteVar2.c;
                                            qteVar2.c = i18;
                                        } else {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            qte qteVar4 = new qte(qteVar);
                                            qteVar4.c(qteVar2);
                                            arrayList4.add(i14 + 1, qteVar4);
                                            qte qteVar5 = new qte(qteVar2);
                                            qteVar5.b = qteVar.c;
                                            i14 += 2;
                                            arrayList4.add(i14, qteVar5);
                                            size3 += 2;
                                            int i182 = qteVar.b;
                                            qteVar.b = qteVar2.c;
                                            qteVar2.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = qteVar.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = qteVar2.c;
                                            if (i19 == i20) {
                                                qteVar2.c(qteVar);
                                            } else if (i19 >= i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                qte qteVar6 = new qte(qteVar);
                                                qteVar6.b = qteVar2.c;
                                                i14++;
                                                arrayList4.add(i14, qteVar6);
                                                size3++;
                                                qteVar2.c(qteVar);
                                            } else {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                qte qteVar7 = new qte(qteVar2);
                                                qteVar7.c(qteVar);
                                                qteVar7.c = qteVar.c;
                                                i14++;
                                                arrayList4.add(i14, qteVar7);
                                                size3++;
                                                qteVar2.b = qteVar.c;
                                            }
                                            qteVar.c = i16;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    }
                                }
                            }
                        }
                        i11++;
                        i9 = i5;
                        i8 = i3;
                    } else {
                        i3 = i8;
                        int size4 = arrayList4.size();
                        for (int i21 = 0; i21 < size4; i21++) {
                            qte qteVar8 = (qte) arrayList4.get(i21);
                            int i22 = qteVar8.b;
                            if (i22 >= 0 && i22 < (i4 = qteVar8.c) && i4 <= charSequence.length()) {
                            }
                        }
                        arrayList2 = arrayList4;
                    }
                }
            }
            v0 = arrayList2 != null ? arrayList2 : v0(arrayList, charSequence, i);
        } else {
            v0 = v0(arrayList, charSequence, i);
            i3 = 1;
        }
        for (int i23 = 0; i23 < Math.min(1000, v0.size()); i23++) {
            qte qteVar9 = (qte) v0.get(i23);
            f(new rte(qteVar9, 0), qteVar9.b, qteVar9.c, spannable, i3);
        }
    }

    public static boolean k(kzb kzbVar, kzb kzbVar2) {
        return (B0(kzbVar) || B0(kzbVar2)) ? B0(kzbVar) == B0(kzbVar2) : kzbVar.emojify == kzbVar2.emojify && TextUtils.equals(kzbVar.to_lang, kzbVar2.to_lang) && kbi.a(kzbVar.tone, kzbVar2.tone);
    }

    public static okb m0(mkb mkbVar) {
        ArrayList<okb> arrayList = mkbVar.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            okb okbVar = arrayList.get(i);
            i++;
            okb okbVar2 = okbVar;
            if (okbVar2.name.equals("default_static")) {
                return okbVar2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, qx4 qx4Var) {
        fec fecVar;
        URLSpan[] uRLSpanArr;
        CharSequence charSequence2 = charSequence;
        Matcher matcher = pattern.matcher(charSequence2);
        int i = 0;
        int i3 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            boolean z = !(charSequence2 instanceof Spannable) || (uRLSpanArr = (URLSpan[]) ((Spannable) charSequence2).getSpans(matcher.start() - i3, matcher.end() - i3, URLSpan.class)) == null || uRLSpanArr.length <= 0;
            if (z) {
                fecVar = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    fec fecVar2 = (fec) arrayList.get(i4);
                    if ((fecVar2 instanceof yec) || (fecVar2 instanceof mec)) {
                        int start = matcher.start() - i3;
                        int end = matcher.end() - i3;
                        int i5 = fecVar2.offset;
                        if (pm.D1(start, end, i5, fecVar2.length + i5)) {
                            z = false;
                            break;
                        }
                    } else {
                        if ((fecVar2 instanceof ffc) || (fecVar2 instanceof cfc)) {
                            int i6 = fecVar2.offset + fecVar2.length;
                            if (!pm.D1(matcher.start() - i3, matcher.start(1) - i3, fecVar2.offset, i6)) {
                                if (!pm.D1(matcher.end(1) - i3, matcher.end() - i3, fecVar2.offset, i6)) {
                                    continue;
                                } else if ((fecVar2 instanceof ffc) && i6 == matcher.end() - i3 && matcher.end(1) - i3 > fecVar2.offset) {
                                    fecVar = fecVar2;
                                }
                            }
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                fecVar = null;
            }
            if (z) {
                charSequence2 = ((Object) charSequence2.subSequence(0, matcher.start() - i3)) + group + ((Object) charSequence2.subSequence(matcher.end() - i3, charSequence2.length()));
                fec fecVar3 = (fec) qx4Var.k(null);
                fecVar3.offset = matcher.start() - i3;
                int length = group.length();
                fecVar3.length = length;
                int i7 = fecVar3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    fec fecVar4 = (fec) arrayList.get(i9);
                    int i10 = fecVar4.offset;
                    if (i10 > i8) {
                        fecVar4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        fecVar4.offset = i10 - 2;
                    }
                }
                if (fecVar != null) {
                    fecVar.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str = fecVar.url;
                    if (str != null && str.endsWith(substring)) {
                        String str2 = fecVar.url;
                        fecVar.url = str2.substring(0, str2.length() - substring.length());
                    }
                }
                arrayList.add(fecVar3);
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return charSequence2;
    }

    public static void p1(ImageReceiver imageReceiver, tq5 tq5Var, String str) {
        if (a3i.e(8200)) {
            imageReceiver.y1 = "preload";
            imageReceiver.R(0);
            imageReceiver.b0(tq5Var, str, null, null, 0, 11);
        }
    }

    public static long q(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i3);
            if (document != null) {
                j = s(j, document.id);
            }
        }
        return j;
    }

    public static long s(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long s0(TLRPC.Document document) {
        if (document == null) {
            return -1L;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                q6c q6cVar = jvbVar.stickerset;
                if (q6cVar instanceof a7c) {
                    return q6cVar.id;
                }
                return -1L;
            }
        }
        return -1L;
    }

    public static long t(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null) {
                if (!((dpd) arrayList.get(i)).set.archived) {
                    j = s(j, r3.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(fac facVar) {
        boolean z = facVar instanceof TLRPC.TL_message_secret;
        if (!z || (!((z77.s1(facVar) instanceof fgc) || z77.Z4(facVar) || z77.H3(facVar)) || z77.s1(facVar).ttl_seconds == 0 || z77.s1(facVar).ttl_seconds > 60)) {
            return (z || !(facVar instanceof thc) || (!((z77.s1(facVar) instanceof fgc) || (z77.s1(facVar) instanceof rfc)) || z77.s1(facVar).ttl_seconds == 0)) && i0(facVar) != -1;
        }
        return false;
    }

    public static ArrayList v0(ArrayList arrayList, CharSequence charSequence, int i) {
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && charSequence != null && charSequence.length() != 0 && arrayList.size() <= 1000) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                fec fecVar = (fec) arrayList.get(i6);
                if (fecVar != null) {
                    arrayList3.add(fecVar);
                }
            }
            Collections.sort(arrayList3, new ic6((byte) 13));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                fec fecVar2 = (fec) arrayList3.get(i8);
                if (fecVar2.length > 0 && (i3 = fecVar2.offset) >= 0 && i3 < charSequence.length()) {
                    int i9 = fecVar2.offset;
                    int min = Math.min(fecVar2.length, charSequence.length() - i9) + i9;
                    if (!(fecVar2 instanceof nec)) {
                        qte qteVar = new qte();
                        qteVar.b = i9;
                        qteVar.c = min;
                        if (fecVar2 instanceof zec) {
                            i4 = 256;
                            qteVar.a = 256;
                        } else if (fecVar2 instanceof afc) {
                            i4 = 8;
                            qteVar.a = 8;
                        } else if (fecVar2 instanceof dfc) {
                            i4 = 16;
                            qteVar.a = 16;
                        } else if (fecVar2 instanceof jec) {
                            qteVar.a = 1;
                            i4 = 1;
                        } else if (fecVar2 instanceof uec) {
                            i4 = 2;
                            qteVar.a = 2;
                        } else if ((fecVar2 instanceof mec) || (fecVar2 instanceof yec)) {
                            i4 = 4;
                            qteVar.a = 4;
                        } else {
                            if (fecVar2 instanceof wec) {
                                qteVar.a = 64;
                                qteVar.d = fecVar2;
                            } else if (fecVar2 instanceof gec) {
                                qteVar.a = 64;
                                qteVar.d = fecVar2;
                            } else {
                                i4 = 128;
                                qteVar.a = 128;
                                qteVar.d = fecVar2;
                            }
                            i4 = 64;
                        }
                        if (fecVar2 instanceof bfc) {
                            i4 |= 1024;
                            qteVar.a = i4;
                        }
                        qteVar.a = i4 & i;
                        arrayList4.add(qteVar);
                        int i10 = i7 + 1;
                        iArr[i7] = i9;
                        i7 += 2;
                        iArr[i10] = min;
                    }
                }
            }
            if (i7 != 0) {
                Arrays.sort(iArr, 0, i7);
                int i11 = 0;
                loop2: while (i11 < i7) {
                    int i12 = iArr[i11];
                    while (i11 < i7) {
                        int i13 = iArr[i11];
                        if (i13 == i12) {
                            i11++;
                        } else {
                            int size3 = arrayList4.size();
                            qte qteVar2 = null;
                            int i14 = TLObject.FLAG_31;
                            for (int i15 = i5; i15 < size3; i15++) {
                                qte qteVar3 = (qte) arrayList4.get(i15);
                                if (qteVar3.b <= i12 && qteVar3.c >= i13) {
                                    if (qteVar2 == null) {
                                        qteVar2 = new qte();
                                        qteVar2.b = i12;
                                        qteVar2.c = i13;
                                    }
                                    qteVar2.a |= qteVar3.a;
                                    fec fecVar3 = qteVar3.d;
                                    if (fecVar3 != null && (qteVar2.d == null || qteVar3.b > i14)) {
                                        qteVar2.d = fecVar3;
                                        i14 = qteVar3.b;
                                    }
                                }
                            }
                            if (qteVar2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    qte qteVar4 = (qte) c50.g(1, arrayList2);
                                    if (qteVar4.c == qteVar2.b && qteVar4.a == qteVar2.a && qteVar4.d == qteVar2.d) {
                                        qteVar4.c = qteVar2.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(qteVar2);
                            }
                            i5 = 0;
                        }
                    }
                    break loop2;
                }
            }
        }
        return arrayList2;
    }

    public static boolean w(mkb mkbVar, TLObject tLObject) {
        s8d s8dVar = tLObject instanceof s8d ? (s8d) tLObject : null;
        iqb iqbVar = tLObject instanceof iqb ? (iqb) tLObject : null;
        ArrayList<wkb> arrayList = mkbVar.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wkb wkbVar = arrayList.get(i);
            i++;
            wkb wkbVar2 = wkbVar;
            if (wkbVar2 == wkb.e && s8dVar != null && s8dVar.bot && s8dVar.id == mkbVar.bot_id) {
                return true;
            }
            if (wkbVar2 == wkb.a && s8dVar != null && s8dVar.bot && s8dVar.id != mkbVar.bot_id) {
                return true;
            }
            if (wkbVar2 == wkb.d && s8dVar != null && !s8dVar.bot) {
                return true;
            }
            if (wkbVar2 == wkb.c && iqbVar != null && !gd2.V(iqbVar)) {
                return true;
            }
            if (wkbVar2 == wkb.b && iqbVar != null && gd2.V(iqbVar)) {
                return true;
            }
        }
        return false;
    }

    public static String z0(q6c q6cVar) {
        if (q6cVar instanceof a7c) {
            return "id" + q6cVar.id + "access_hash" + q6cVar.access_hash;
        }
        if (q6cVar instanceof c7c) {
            return "short" + q6cVar.short_name;
        }
        if (q6cVar instanceof z6c) {
            return "empty";
        }
        if (q6cVar instanceof s6c) {
            return "animatedEmoji";
        }
        if (q6cVar instanceof y6c) {
            return "emojiGenericAnimations";
        }
        if (q6cVar instanceof v6c) {
            return "emojiChannelDefaultStatuses";
        }
        if (!(q6cVar instanceof t6c)) {
            return q6cVar instanceof b7c ? "premiumGifts" : q6cVar instanceof x6c ? "defaultTopicIcons" : q6cVar instanceof w6c ? "emojiDefaultStatuses" : q6cVar instanceof d7c ? "tonGifts" : "null";
        }
        return "dice" + ((t6c) q6cVar).emoticon;
    }

    public final void A() {
        if (this.A0[0]) {
            return;
        }
        if (!this.B0[0] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[0]) >= 3600) {
            O0(false, true);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:12|13|(3:15|16|(1:(2:19|20)(1:21))(1:22))(2:147|(1:149)(2:150|(19:152|153|24|(1:(1:(2:28|29)(1:30))(3:31|(2:33|34)|129))(2:130|(3:132|(2:134|34)|129)(7:135|(2:137|138)(2:140|(2:142|143)(3:144|(2:146|34)|129))|139|(1:(3:93|94|95)(3:38|39|(6:(1:42)(1:75)|43|(1:45)(1:(2:65|(1:67)(1:68))(2:69|(1:74)(1:73)))|(1:47)(1:63)|48|(2:50|(2:59|60)(3:(1:55)(1:58)|56|57))(2:61|62))(4:76|(1:78)(2:81|(2:83|(1:85)(1:86))(2:87|(1:92)(1:91)))|79|80)))(1:128)|(10:98|99|100|101|(4:103|(1:105)(1:115)|106|107)(4:116|(1:118)|119|120)|108|109|110|111|112)|39|(0)(0)))|35|(0)(0)|(0)|98|99|100|101|(0)(0)|108|109|110|111|112|39|(0)(0))(1:(2:155|156)(1:157))))|23|24|(0)(0)|35|(0)(0)|(0)|98|99|100|101|(0)(0)|108|109|110|111|112|39|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x015d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01cb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01cc, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125 A[Catch: all -> 0x015d, TRY_ENTER, TryCatch #4 {all -> 0x015d, blocks: (B:103:0x0125, B:105:0x0130, B:106:0x0139, B:115:0x0136, B:118:0x014e), top: B:101:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0143 A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01cb, blocks: (B:100:0x0111, B:108:0x0197, B:111:0x01c6, B:116:0x0143, B:120:0x0160), top: B:99:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0092 A[Catch: Exception -> 0x0318, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0318, blocks: (B:12:0x001f, B:39:0x01d0, B:43:0x01e9, B:45:0x0210, B:47:0x024c, B:48:0x027e, B:50:0x0288, B:52:0x028c, B:56:0x0297, B:58:0x0293, B:59:0x029c, B:60:0x02a3, B:61:0x02a4, B:62:0x02ab, B:65:0x0219, B:67:0x021d, B:68:0x0226, B:69:0x022f, B:71:0x0235, B:73:0x0239, B:74:0x0242, B:76:0x02af, B:78:0x02b6, B:79:0x02f5, B:83:0x02c0, B:85:0x02c4, B:86:0x02ce, B:87:0x02d8, B:89:0x02de, B:91:0x02e2, B:92:0x02ec, B:122:0x01cd, B:130:0x0092, B:135:0x00af, B:140:0x00bd, B:144:0x00ce, B:147:0x0052, B:150:0x0067, B:152:0x006d, B:155:0x0312, B:4:0x0010), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02af A[Catch: Exception -> 0x0318, TryCatch #2 {Exception -> 0x0318, blocks: (B:12:0x001f, B:39:0x01d0, B:43:0x01e9, B:45:0x0210, B:47:0x024c, B:48:0x027e, B:50:0x0288, B:52:0x028c, B:56:0x0297, B:58:0x0293, B:59:0x029c, B:60:0x02a3, B:61:0x02a4, B:62:0x02ab, B:65:0x0219, B:67:0x021d, B:68:0x0226, B:69:0x022f, B:71:0x0235, B:73:0x0239, B:74:0x0242, B:76:0x02af, B:78:0x02b6, B:79:0x02f5, B:83:0x02c0, B:85:0x02c4, B:86:0x02ce, B:87:0x02d8, B:89:0x02de, B:91:0x02e2, B:92:0x02ec, B:122:0x01cd, B:130:0x0092, B:135:0x00af, B:140:0x00bd, B:144:0x00ce, B:147:0x0052, B:150:0x0067, B:152:0x006d, B:155:0x0312, B:4:0x0010), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(long j, int i, fv0 fv0Var) {
        Intent L;
        iqb O0;
        s8d s8dVar;
        s8d b22;
        String m;
        TLRPC.FileLocation fileLocation;
        String M0;
        String str;
        boolean z;
        TLRPC.FileLocation fileLocation2;
        Bitmap bitmap;
        int i3;
        PendingIntent pendingIntent;
        boolean z2 = true;
        if (i == 0) {
            try {
                L = L(j);
            } catch (Exception e) {
                e = e;
                qe4.g(e, z2);
                return;
            }
        } else {
            try {
                L = K(j);
            } catch (Exception e3) {
                e = e3;
                z2 = true;
                qe4.g(e, z2);
                return;
            }
        }
        Intent intent = L;
        if (intent == null) {
            if (fv0Var != null) {
                fv0Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (nth.B(j)) {
            TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
            if (c1 == null) {
                if (fv0Var != null) {
                    fv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
        } else if (nth.D(j)) {
            b22 = getMessagesController().b2(Long.valueOf(j));
        } else {
            if (!nth.y(j)) {
                if (fv0Var != null) {
                    fv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            O0 = getMessagesController().O0(Long.valueOf(-j));
            s8dVar = null;
            if (s8dVar != null) {
                if (O0 == null) {
                    if (fv0Var != null) {
                        fv0Var.a(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                m = O0.title;
                wsb wsbVar = O0.photo;
                if (wsbVar != null) {
                    fileLocation = wsbVar.photo_small;
                    TLRPC.FileLocation fileLocation3 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation3;
                }
                str = m;
                fileLocation2 = null;
            } else if (i == i2) {
                m = iif.r(gg7.w1(this.currentAccount).b2(Long.valueOf(j)));
                q9d q9dVar = s8dVar.photo;
                if (q9dVar != null) {
                    fileLocation = q9dVar.photo_small;
                    TLRPC.FileLocation fileLocation32 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation32;
                }
                str = m;
                fileLocation2 = null;
            } else {
                if (iif.B(s8dVar)) {
                    M0 = rf6.M0(2131745795, null);
                } else if (iif.D(s8dVar)) {
                    M0 = rf6.M0(2131745430, null);
                } else {
                    m = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                    q9d q9dVar2 = s8dVar.photo;
                    if (q9dVar2 != null) {
                        fileLocation = q9dVar2.photo_small;
                        TLRPC.FileLocation fileLocation322 = fileLocation;
                        str = m;
                        fileLocation2 = fileLocation322;
                    }
                    str = m;
                    fileLocation2 = null;
                }
                str = M0;
                z = true;
                fileLocation2 = null;
                if (z) {
                    bitmap = null;
                } else {
                    if (fileLocation2 == null) {
                        bitmap = null;
                        if (Build.VERSION.SDK_INT >= 26) {
                            Intent intent2 = new Intent();
                            if (bitmap != null) {
                                intent2.putExtra("android.intent.extra.shortcut.ICON", bitmap);
                            } else if (s8dVar != null) {
                                if (s8dVar.bot) {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_bot));
                                } else {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_user));
                                }
                            } else if (!gd2.T(O0) || O0.megagroup) {
                                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_group));
                            } else {
                                intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_channel));
                            }
                            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                            intent2.putExtra("android.intent.extra.shortcut.NAME", str);
                            intent2.putExtra("duplicate", false);
                            intent2.setAction("com.android.launcher.action.INSTALL_SHORTCUT");
                            a.b.sendBroadcast(intent2);
                            return;
                        }
                        String str2 = i == 0 ? "sdid_" : "bdid_";
                        Context context = a.b;
                        wma wmaVar = new wma();
                        wmaVar.a = context;
                        wmaVar.b = str2 + j;
                        wmaVar.e = str;
                        wmaVar.c = new Intent[]{intent};
                        if (bitmap != null) {
                            wmaVar.h = IconCompat.c(bitmap);
                        } else if (s8dVar != null) {
                            if (s8dVar.bot) {
                                wmaVar.h = IconCompat.d(a.b, R.drawable.book_bot);
                            } else {
                                wmaVar.h = IconCompat.d(a.b, R.drawable.book_user);
                            }
                        } else if (!gd2.T(O0) || O0.megagroup) {
                            wmaVar.h = IconCompat.d(a.b, R.drawable.book_group);
                        } else {
                            wmaVar.h = IconCompat.d(a.b, R.drawable.book_channel);
                        }
                        if (fv0Var != null) {
                            byte[] bArr = new byte[16];
                            Utilities.c.nextBytes(bArr);
                            String f = Utilities.f(bArr);
                            Intent intent3 = new Intent(a.b, (Class<?>) ShortcutResultReceiver.class);
                            intent3.putExtra("account", this.currentAccount);
                            intent3.putExtra("req_id", f);
                            pendingIntent = PendingIntent.getBroadcast(a.b, 0, intent3, 167772160);
                            this.s1.put(f, fv0Var);
                        } else {
                            pendingIntent = null;
                        }
                        Context context2 = a.b;
                        if (TextUtils.isEmpty(wmaVar.e)) {
                            throw new IllegalArgumentException("Shortcut must have a non-empty label");
                        }
                        Intent[] intentArr = wmaVar.c;
                        if (intentArr == null || intentArr.length == 0) {
                            throw new IllegalArgumentException("Shortcut must have an intent");
                        }
                        bna.s(context2, wmaVar, pendingIntent == null ? null : pendingIntent.getIntentSender());
                        return;
                    }
                    try {
                        getFileLoader().getClass();
                        bitmap = BitmapFactory.decodeFile(le4.M(fileLocation2, null, true, true).toString());
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        bitmap = null;
                        qe4.g(th2, z2);
                        if (Build.VERSION.SDK_INT >= 26) {
                        }
                    }
                }
                if (!z || bitmap != null) {
                    int M = pm.M(58.0f);
                    Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(0);
                    Canvas canvas = new Canvas(createBitmap);
                    if (z) {
                        nd0 nd0Var = new nd0(0, s8dVar);
                        if (iif.B(s8dVar)) {
                            nd0Var.f(12);
                        } else {
                            nd0Var.f(1);
                        }
                        nd0Var.setBounds(0, 0, M, M);
                        nd0Var.draw(canvas);
                        i3 = M;
                    } else {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        if (e2 == null) {
                            e2 = new Paint(1);
                            g2 = new RectF();
                        }
                        float width = M / bitmap.getWidth();
                        canvas.save();
                        canvas.scale(width, width);
                        e2.setShader(bitmapShader);
                        i3 = M;
                        g2.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                        canvas.drawRoundRect(g2, bitmap.getWidth(), bitmap.getHeight(), e2);
                        canvas.restore();
                    }
                    Drawable drawable = a.b.getResources().getDrawable(R.drawable.book_logo);
                    int M2 = pm.M(15.0f);
                    int i4 = i3 - M2;
                    int M3 = i4 - pm.M(2.0f);
                    int M4 = i4 - pm.M(2.0f);
                    drawable.setBounds(M3, M4, M3 + M2, M2 + M4);
                    drawable.draw(canvas);
                    canvas.setBitmap(null);
                    bitmap = createBitmap;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                }
            }
            z = false;
            if (z) {
            }
            if (!z) {
            }
            int M5 = pm.M(58.0f);
            Bitmap createBitmap2 = Bitmap.createBitmap(M5, M5, Bitmap.Config.ARGB_8888);
            createBitmap2.eraseColor(0);
            Canvas canvas2 = new Canvas(createBitmap2);
            if (z) {
            }
            Drawable drawable2 = a.b.getResources().getDrawable(R.drawable.book_logo);
            int M22 = pm.M(15.0f);
            int i42 = i3 - M22;
            int M32 = i42 - pm.M(2.0f);
            int M42 = i42 - pm.M(2.0f);
            drawable2.setBounds(M32, M42, M32 + M22, M22 + M42);
            drawable2.draw(canvas2);
            canvas2.setBitmap(null);
            bitmap = createBitmap2;
            if (Build.VERSION.SDK_INT >= 26) {
            }
        }
        s8dVar = b22;
        O0 = null;
        if (s8dVar != null) {
        }
        z = false;
        if (z) {
        }
        if (!z) {
        }
        int M52 = pm.M(58.0f);
        Bitmap createBitmap22 = Bitmap.createBitmap(M52, M52, Bitmap.Config.ARGB_8888);
        createBitmap22.eraseColor(0);
        Canvas canvas22 = new Canvas(createBitmap22);
        if (z) {
        }
        Drawable drawable22 = a.b.getResources().getDrawable(R.drawable.book_logo);
        int M222 = pm.M(15.0f);
        int i422 = i3 - M222;
        int M322 = i422 - pm.M(2.0f);
        int M422 = i422 - pm.M(2.0f);
        drawable22.setBounds(M322, M422, M322 + M222, M222 + M422);
        drawable22.draw(canvas22);
        canvas22.setBitmap(null);
        bitmap = createBitmap22;
        if (Build.VERSION.SDK_INT >= 26) {
        }
    }

    public final void A1(int i, int i3, ArrayList arrayList, boolean z) {
        if (arrayList != null && i3 != 0) {
            ArrayList arrayList2 = this.h;
            arrayList2.clear();
            HashMap hashMap = this.r;
            hashMap.clear();
            ArrayList arrayList3 = this.n;
            arrayList3.clear();
            arrayList2.addAll(arrayList);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ((blb) arrayList2.get(i4)).positionInList = i4;
                hashMap.put(((blb) arrayList2.get(i4)).reaction, (blb) arrayList2.get(i4));
                if (!((blb) arrayList2.get(i4)).inactive) {
                    arrayList3.add((blb) arrayList2.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            pm.h3(new rv6(this, (byte) 6));
        }
        this.w = false;
        if (!z) {
            getMessagesStorage().a.b(new mt6(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, (byte) 1));
        } else {
            System.currentTimeMillis();
            W0(false, Integer.valueOf(i));
        }
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final cw6 cw6Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            cw6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() { // from class: uv6
                @Override // java.lang.Runnable
                public final void run() {
                    cw6 cw6Var2 = cw6.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = cw6Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        int i6 = z4 ? cw6Var2.getMessagesController().d3 : (b == 3 || b == 7) ? ws7.d3 : b == 2 ? cw6Var2.getMessagesController().c3 : cw6Var2.getMessagesController().b3;
                        sQLiteDatabase.beginTransaction();
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int size = arrayList3.size();
                        int i7 = z4 ? 2 : b == 0 ? 3 : b == 1 ? 4 : b == 3 ? 6 : b == 5 ? 7 : b == 7 ? 8 : 5;
                        boolean z5 = z2;
                        if (z5) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE type = " + i7).stepThis().dispose();
                        }
                        int i8 = 0;
                        while (i8 < size && i8 != i6) {
                            TLRPC.Document document = (TLRPC.Document) arrayList3.get(i8);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i9 = i8;
                            sb.append(document.id);
                            executeFast.bindString(1, sb.toString());
                            executeFast.bindInteger(2, i7);
                            executeFast.bindString(3, "");
                            executeFast.bindString(4, "");
                            executeFast.bindString(5, "");
                            executeFast.bindInteger(6, 0);
                            executeFast.bindInteger(7, 0);
                            executeFast.bindInteger(8, 0);
                            int i10 = i5;
                            if (i10 == 0) {
                                i10 = size - i9;
                            }
                            executeFast.bindInteger(9, i10);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                            document.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(10, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            i8 = i9 + 1;
                        }
                        executeFast.dispose();
                        sQLiteDatabase.commitTransaction();
                        if (z5 || arrayList3.size() < i6) {
                            return;
                        }
                        sQLiteDatabase.beginTransaction();
                        while (i6 < arrayList3.size()) {
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((TLRPC.Document) arrayList3.get(i6)).id + "' AND type = " + i7).stepThis().dispose();
                            i6++;
                        }
                        sQLiteDatabase.commitTransaction();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
            });
        } else {
            cw6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            pm.h3(new vv6(cw6Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            dpd r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.p0 || System.currentTimeMillis() - getUserConfig().j0 < 86400000) {
            return;
        }
        this.p0 = true;
        fce fceVar = new fce();
        fceVar.stickerset = new b7c();
        getConnectionsManager().sendRequest(fceVar, new ys6(this, (byte) 5));
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        pm.h3(new w03((Object) this, i, (byte) 24));
        Utilities.d.b(new it6(this, z, arrayList, i3, j, i, runnable));
    }

    public final void D() {
        if (this.w || Math.abs((System.currentTimeMillis() / 1000) - this.x) < 3600) {
            return;
        }
        W0(true, null);
    }

    public final boolean D0(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.j0;
            if (i >= arrayListArr[2].size()) {
                return false;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayListArr[2].get(i);
            if (document2.id == document.id && document2.dc_id == document.dc_id) {
                return true;
            }
            i++;
        }
    }

    public final void D1(long j, long j3, svb svbVar) {
        kzb kzbVar;
        if (svbVar != null && (kzbVar = svbVar.ai_style) != null) {
            H1(j, kzbVar);
        } else if (j3 == 0) {
            H1(j, null);
        }
    }

    public final void E(int i) {
        if (this.Z[i]) {
            return;
        }
        if (!this.a0[i] || Math.abs((System.currentTimeMillis() / 1000) - this.c0[i]) >= 3600) {
            d1(i, true, false);
        }
    }

    public final boolean E0(long j, boolean z) {
        if (this.N.h(j) >= 0 || (z && this.O.contains(Long.valueOf(j)))) {
            return (z && this.P.contains(Long.valueOf(j))) ? false : true;
        }
        return false;
    }

    public final void E1(e eVar, boolean z, int i, fpd fpdVar) {
        int size = fpdVar.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(fpdVar.sets.get(i3).set.id);
        }
        G0(i, false);
        byte b = 1;
        getNotificationCenter().k(ws7.a1, fpdVar.sets);
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        e eVar2 = z ? eVar : null;
        ArrayList<szc> arrayList = fpdVar.sets;
        m7b m7bVar = new m7b(parentActivity);
        szc szcVar = arrayList.get(0);
        boolean z2 = szcVar.set.masks;
        bf bfVar = m7bVar.a;
        if (z2) {
            m7bVar.d = true;
            bfVar.V = rf6.M0(2131754084, null);
        } else {
            m7bVar.d = false;
            bfVar.V = rf6.M0(2131754079, null);
        }
        m7bVar.c = new ArrayList(arrayList);
        m7bVar.e = eVar2;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        m7bVar.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        bwe.X(textView, ave.A6, null);
        textView.setGravity(g2i.y());
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pm.M(23.0f), pm.M(10.0f), pm.M(23.0f), 0);
        if (szcVar.set.masks) {
            textView.setText(rf6.M0(2131754085, null));
        } else {
            textView.setText(rf6.M0(2131754080, null));
        }
        linearLayout.addView(textView, g2i.o(-2, -2));
        rb9 rb9Var = new rb9(parentActivity, null);
        bfVar.getContext();
        rb9Var.setLayoutManager(new l86(1, false));
        rb9Var.setAdapter(new qma(m7bVar, parentActivity, b));
        rb9Var.setVerticalScrollBarEnabled(false);
        rb9Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        rb9Var.setGlowColor(-657673);
        linearLayout.addView(rb9Var, g2i.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
        m7bVar.g(rf6.M0(2131751964, null), new qba((byte) 23));
        if (eVar2 != null) {
            m7bVar.j(rf6.M0(2131745018, null), new uv9(m7bVar, (byte) 27));
        }
        eVar.showDialog(bfVar);
    }

    public final void F() {
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            dpd r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.q0 || System.currentTimeMillis() - getUserConfig().k0 < 86400000) {
            return;
        }
        this.q0 = true;
        fce fceVar = new fce();
        fceVar.stickerset = new d7c();
        getConnectionsManager().sendRequest(fceVar, new ys6(this, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x045f A[Catch: all -> 0x04dc, TryCatch #6 {all -> 0x04dc, blocks: (B:3:0x0006, B:6:0x000d, B:7:0x002c, B:10:0x0045, B:11:0x0074, B:13:0x007a, B:15:0x008e, B:16:0x009c, B:20:0x00b7, B:23:0x00c5, B:25:0x00c9, B:27:0x00d9, B:29:0x00e4, B:30:0x00f0, B:32:0x00f5, B:33:0x0116, B:35:0x0128, B:37:0x00ee, B:39:0x00ce, B:41:0x00d2, B:46:0x00a6, B:49:0x0130, B:51:0x014c, B:52:0x015b, B:54:0x0161, B:57:0x0171, B:62:0x0177, B:66:0x017d, B:67:0x0207, B:70:0x0253, B:73:0x0259, B:76:0x025e, B:77:0x027b, B:78:0x0287, B:80:0x028d, B:82:0x02a8, B:84:0x02d0, B:87:0x02df, B:89:0x02ec, B:90:0x0301, B:93:0x041a, B:96:0x0434, B:98:0x0453, B:100:0x045f, B:102:0x0473, B:104:0x047d, B:106:0x0481, B:108:0x0484, B:110:0x04ba, B:112:0x0488, B:113:0x048d, B:116:0x048e, B:117:0x0493, B:118:0x0494, B:120:0x049c, B:122:0x04a0, B:124:0x04a3, B:126:0x04ac, B:127:0x04b7, B:129:0x04b2, B:131:0x04c4, B:132:0x04c9, B:135:0x04ca, B:136:0x04cf, B:137:0x0466, B:171:0x040e, B:194:0x02f1, B:196:0x02f7, B:201:0x02ba, B:204:0x0264, B:206:0x026d, B:207:0x0278, B:208:0x0273, B:209:0x04d0, B:210:0x04d5, B:211:0x04d6, B:212:0x04db, B:213:0x0191, B:215:0x019b, B:217:0x01a1, B:218:0x01a7, B:220:0x01ad, B:223:0x01cf, B:225:0x01d5, B:227:0x01e3, B:229:0x01e6, B:232:0x01ec, B:234:0x01f2, B:238:0x01fc, B:240:0x0202), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0473 A[Catch: all -> 0x04dc, TryCatch #6 {all -> 0x04dc, blocks: (B:3:0x0006, B:6:0x000d, B:7:0x002c, B:10:0x0045, B:11:0x0074, B:13:0x007a, B:15:0x008e, B:16:0x009c, B:20:0x00b7, B:23:0x00c5, B:25:0x00c9, B:27:0x00d9, B:29:0x00e4, B:30:0x00f0, B:32:0x00f5, B:33:0x0116, B:35:0x0128, B:37:0x00ee, B:39:0x00ce, B:41:0x00d2, B:46:0x00a6, B:49:0x0130, B:51:0x014c, B:52:0x015b, B:54:0x0161, B:57:0x0171, B:62:0x0177, B:66:0x017d, B:67:0x0207, B:70:0x0253, B:73:0x0259, B:76:0x025e, B:77:0x027b, B:78:0x0287, B:80:0x028d, B:82:0x02a8, B:84:0x02d0, B:87:0x02df, B:89:0x02ec, B:90:0x0301, B:93:0x041a, B:96:0x0434, B:98:0x0453, B:100:0x045f, B:102:0x0473, B:104:0x047d, B:106:0x0481, B:108:0x0484, B:110:0x04ba, B:112:0x0488, B:113:0x048d, B:116:0x048e, B:117:0x0493, B:118:0x0494, B:120:0x049c, B:122:0x04a0, B:124:0x04a3, B:126:0x04ac, B:127:0x04b7, B:129:0x04b2, B:131:0x04c4, B:132:0x04c9, B:135:0x04ca, B:136:0x04cf, B:137:0x0466, B:171:0x040e, B:194:0x02f1, B:196:0x02f7, B:201:0x02ba, B:204:0x0264, B:206:0x026d, B:207:0x0278, B:208:0x0273, B:209:0x04d0, B:210:0x04d5, B:211:0x04d6, B:212:0x04db, B:213:0x0191, B:215:0x019b, B:217:0x01a1, B:218:0x01a7, B:220:0x01ad, B:223:0x01cf, B:225:0x01d5, B:227:0x01e3, B:229:0x01e6, B:232:0x01ec, B:234:0x01f2, B:238:0x01fc, B:240:0x0202), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0494 A[Catch: all -> 0x04dc, TryCatch #6 {all -> 0x04dc, blocks: (B:3:0x0006, B:6:0x000d, B:7:0x002c, B:10:0x0045, B:11:0x0074, B:13:0x007a, B:15:0x008e, B:16:0x009c, B:20:0x00b7, B:23:0x00c5, B:25:0x00c9, B:27:0x00d9, B:29:0x00e4, B:30:0x00f0, B:32:0x00f5, B:33:0x0116, B:35:0x0128, B:37:0x00ee, B:39:0x00ce, B:41:0x00d2, B:46:0x00a6, B:49:0x0130, B:51:0x014c, B:52:0x015b, B:54:0x0161, B:57:0x0171, B:62:0x0177, B:66:0x017d, B:67:0x0207, B:70:0x0253, B:73:0x0259, B:76:0x025e, B:77:0x027b, B:78:0x0287, B:80:0x028d, B:82:0x02a8, B:84:0x02d0, B:87:0x02df, B:89:0x02ec, B:90:0x0301, B:93:0x041a, B:96:0x0434, B:98:0x0453, B:100:0x045f, B:102:0x0473, B:104:0x047d, B:106:0x0481, B:108:0x0484, B:110:0x04ba, B:112:0x0488, B:113:0x048d, B:116:0x048e, B:117:0x0493, B:118:0x0494, B:120:0x049c, B:122:0x04a0, B:124:0x04a3, B:126:0x04ac, B:127:0x04b7, B:129:0x04b2, B:131:0x04c4, B:132:0x04c9, B:135:0x04ca, B:136:0x04cf, B:137:0x0466, B:171:0x040e, B:194:0x02f1, B:196:0x02f7, B:201:0x02ba, B:204:0x0264, B:206:0x026d, B:207:0x0278, B:208:0x0273, B:209:0x04d0, B:210:0x04d5, B:211:0x04d6, B:212:0x04db, B:213:0x0191, B:215:0x019b, B:217:0x01a1, B:218:0x01a7, B:220:0x01ad, B:223:0x01cf, B:225:0x01d5, B:227:0x01e3, B:229:0x01e6, B:232:0x01ec, B:234:0x01f2, B:238:0x01fc, B:240:0x0202), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0466 A[Catch: all -> 0x04dc, TryCatch #6 {all -> 0x04dc, blocks: (B:3:0x0006, B:6:0x000d, B:7:0x002c, B:10:0x0045, B:11:0x0074, B:13:0x007a, B:15:0x008e, B:16:0x009c, B:20:0x00b7, B:23:0x00c5, B:25:0x00c9, B:27:0x00d9, B:29:0x00e4, B:30:0x00f0, B:32:0x00f5, B:33:0x0116, B:35:0x0128, B:37:0x00ee, B:39:0x00ce, B:41:0x00d2, B:46:0x00a6, B:49:0x0130, B:51:0x014c, B:52:0x015b, B:54:0x0161, B:57:0x0171, B:62:0x0177, B:66:0x017d, B:67:0x0207, B:70:0x0253, B:73:0x0259, B:76:0x025e, B:77:0x027b, B:78:0x0287, B:80:0x028d, B:82:0x02a8, B:84:0x02d0, B:87:0x02df, B:89:0x02ec, B:90:0x0301, B:93:0x041a, B:96:0x0434, B:98:0x0453, B:100:0x045f, B:102:0x0473, B:104:0x047d, B:106:0x0481, B:108:0x0484, B:110:0x04ba, B:112:0x0488, B:113:0x048d, B:116:0x048e, B:117:0x0493, B:118:0x0494, B:120:0x049c, B:122:0x04a0, B:124:0x04a3, B:126:0x04ac, B:127:0x04b7, B:129:0x04b2, B:131:0x04c4, B:132:0x04c9, B:135:0x04ca, B:136:0x04cf, B:137:0x0466, B:171:0x040e, B:194:0x02f1, B:196:0x02f7, B:201:0x02ba, B:204:0x0264, B:206:0x026d, B:207:0x0278, B:208:0x0273, B:209:0x04d0, B:210:0x04d5, B:211:0x04d6, B:212:0x04db, B:213:0x0191, B:215:0x019b, B:217:0x01a1, B:218:0x01a7, B:220:0x01ad, B:223:0x01cf, B:225:0x01d5, B:227:0x01e3, B:229:0x01e6, B:232:0x01ec, B:234:0x01f2, B:238:0x01fc, B:240:0x0202), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x032f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0453 A[Catch: all -> 0x04dc, TryCatch #6 {all -> 0x04dc, blocks: (B:3:0x0006, B:6:0x000d, B:7:0x002c, B:10:0x0045, B:11:0x0074, B:13:0x007a, B:15:0x008e, B:16:0x009c, B:20:0x00b7, B:23:0x00c5, B:25:0x00c9, B:27:0x00d9, B:29:0x00e4, B:30:0x00f0, B:32:0x00f5, B:33:0x0116, B:35:0x0128, B:37:0x00ee, B:39:0x00ce, B:41:0x00d2, B:46:0x00a6, B:49:0x0130, B:51:0x014c, B:52:0x015b, B:54:0x0161, B:57:0x0171, B:62:0x0177, B:66:0x017d, B:67:0x0207, B:70:0x0253, B:73:0x0259, B:76:0x025e, B:77:0x027b, B:78:0x0287, B:80:0x028d, B:82:0x02a8, B:84:0x02d0, B:87:0x02df, B:89:0x02ec, B:90:0x0301, B:93:0x041a, B:96:0x0434, B:98:0x0453, B:100:0x045f, B:102:0x0473, B:104:0x047d, B:106:0x0481, B:108:0x0484, B:110:0x04ba, B:112:0x0488, B:113:0x048d, B:116:0x048e, B:117:0x0493, B:118:0x0494, B:120:0x049c, B:122:0x04a0, B:124:0x04a3, B:126:0x04ac, B:127:0x04b7, B:129:0x04b2, B:131:0x04c4, B:132:0x04c9, B:135:0x04ca, B:136:0x04cf, B:137:0x0466, B:171:0x040e, B:194:0x02f1, B:196:0x02f7, B:201:0x02ba, B:204:0x0264, B:206:0x026d, B:207:0x0278, B:208:0x0273, B:209:0x04d0, B:210:0x04d5, B:211:0x04d6, B:212:0x04db, B:213:0x0191, B:215:0x019b, B:217:0x01a1, B:218:0x01a7, B:220:0x01ad, B:223:0x01cf, B:225:0x01d5, B:227:0x01e3, B:229:0x01e6, B:232:0x01ec, B:234:0x01f2, B:238:0x01fc, B:240:0x0202), top: B:2:0x0006 }] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(ArrayList arrayList, boolean z) {
        String str;
        s8d s8dVar;
        int i;
        iqb iqbVar;
        String str2;
        TLRPC.FileLocation fileLocation;
        Intent intent;
        String str3;
        Bitmap bitmap;
        Bitmap bitmap2;
        StringBuilder sb;
        iqb O0;
        char c;
        StringBuilder sb2;
        wsb wsbVar;
        q9d q9dVar;
        cw6 cw6Var = this;
        ArrayList arrayList2 = arrayList;
        try {
            if (oia.o == null) {
                oia.o = UUID.randomUUID().toString();
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("directShareHash2", oia.o).commit();
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            String str4 = "compose";
            iqb iqbVar2 = null;
            if (z) {
                StringBuilder sb3 = new StringBuilder();
                HashSet hashSet = new HashSet();
                sb3.append(cw6Var.currentAccount);
                char c3 = ';';
                sb3.append(';');
                sb3.append(oia.s0);
                sb3.append(';');
                sb3.append(oia.o);
                sb3.append(';');
                sb3.append(rf6.M0(2131747876, null));
                hashSet.add("compose");
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    String str5 = str4;
                    long G1 = z77.G1(((v1d) arrayList2.get(i3)).peer);
                    s8d b22 = nth.D(G1) ? cw6Var.getMessagesController().b2(Long.valueOf(G1)) : null;
                    if (nth.D(G1)) {
                        sb = sb3;
                        O0 = null;
                    } else {
                        sb = sb3;
                        O0 = cw6Var.getMessagesController().O0(Long.valueOf(-G1));
                    }
                    if ((b22 == null || iif.z(b22)) && O0 == null) {
                        c = c3;
                        sb2 = sb;
                    } else {
                        TLRPC.FileLocation fileLocation2 = (b22 == null || (q9dVar = b22.photo) == null) ? (O0 == null || (wsbVar = O0.photo) == null) ? null : wsbVar.photo_small : q9dVar.photo_small;
                        sb2 = sb;
                        sb2.append(c3);
                        sb2.append(G1);
                        sb2.append(c3);
                        sb2.append(b22 != null ? uv2.m(0, b22.first_name, b22.last_name) : O0.title);
                        if (fileLocation2 != null) {
                            cw6Var.getFileLoader().getClass();
                            File M = le4.M(fileLocation2, null, true, true);
                            c = ';';
                            sb2.append(';');
                            sb2.append(M);
                            sb2.append(';');
                            sb2.append(M.exists());
                        } else {
                            c = ';';
                        }
                        hashSet.add("did3_" + G1);
                    }
                    i3++;
                    c3 = c;
                    sb3 = sb2;
                    str4 = str5;
                }
                String str6 = str4;
                String a = Utilities.a(sb3.toString());
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                if (TextUtils.equals(a, sharedPreferences.getString("shortcutsContentHash", null))) {
                    HashSet hashSet2 = new HashSet();
                    for (wma wmaVar : bna.f(a.b)) {
                        if (!wmaVar.b.startsWith("ndid_")) {
                            hashSet2.add(wmaVar.b);
                        }
                    }
                    if (hashSet2.equals(hashSet)) {
                        return;
                    }
                }
                sharedPreferences.edit().putString("shortcutsContentHash", a).apply();
                bna.o(a.b);
                str = str6;
            } else {
                List f = bna.f(a.b);
                if (f == null || f.isEmpty()) {
                    str = "compose";
                } else {
                    str = "compose";
                    arrayList4.add(str);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        arrayList4.add("did3_" + z77.G1(((v1d) arrayList2.get(i4)).peer));
                    }
                    for (int i5 = 0; i5 < f.size(); i5++) {
                        String str7 = ((wma) f.get(i5)).b;
                        if (!arrayList4.remove(str7)) {
                            arrayList5.add(str7);
                        }
                        arrayList3.add(str7);
                    }
                    if (arrayList4.isEmpty() && arrayList5.isEmpty()) {
                        return;
                    }
                }
                if (!arrayList5.isEmpty()) {
                    bna.p(a.b, arrayList5);
                }
            }
            Intent intent2 = new Intent(a.b, (Class<?>) LaunchActivity.class);
            intent2.setAction("new_dialog");
            ArrayList arrayList6 = new ArrayList();
            Context context = a.b;
            wma wmaVar2 = new wma();
            wmaVar2.a = context;
            wmaVar2.b = str;
            wmaVar2.e = rf6.M0(2131747876, null);
            wmaVar2.f = rf6.M0(2131747876, null);
            wmaVar2.h = IconCompat.d(a.b, R.drawable.shortcut_compose);
            wmaVar2.m = 0;
            wmaVar2.c = new Intent[]{intent2};
            if (TextUtils.isEmpty(wmaVar2.e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = wmaVar2.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (z) {
                bna.n(a.b, wmaVar2);
            } else {
                arrayList6.add(wmaVar2);
                if (arrayList3.contains(str)) {
                    bna.A(a.b, arrayList6);
                } else {
                    bna.a(a.b, arrayList6);
                }
                arrayList6.clear();
            }
            HashSet hashSet3 = new HashSet(1);
            hashSet3.add(b2);
            int i6 = 0;
            while (i6 < arrayList2.size()) {
                Intent intent3 = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
                long G12 = z77.G1(((v1d) arrayList2.get(i6)).peer);
                if (nth.D(G12)) {
                    intent3.putExtra("userId", G12);
                    s8dVar = cw6Var.getMessagesController().b2(Long.valueOf(G12));
                } else {
                    long j = -G12;
                    iqb O02 = cw6Var.getMessagesController().O0(Long.valueOf(j));
                    intent3.putExtra("chatId", j);
                    iqbVar2 = O02;
                    s8dVar = null;
                }
                if ((s8dVar == null || iif.z(s8dVar)) && iqbVar2 == null) {
                    i = i6;
                    iqbVar = null;
                } else if (s8dVar != null) {
                    str2 = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                    q9d q9dVar2 = s8dVar.photo;
                    if (q9dVar2 != null) {
                        fileLocation = q9dVar2.photo_small;
                        intent3.putExtra("currentAccount", cw6Var.currentAccount);
                        intent3.setAction("com.tmessages.openchat" + G12);
                        intent3.putExtra("dialogId", G12);
                        intent3.putExtra("hash", oia.o);
                        intent3.addFlags(67108864);
                        if (fileLocation == null) {
                            try {
                                try {
                                    cw6Var.getFileLoader().getClass();
                                    try {
                                        bitmap = BitmapFactory.decodeFile(le4.M(fileLocation, null, true, true).toString());
                                        if (bitmap != 0) {
                                            try {
                                                int M2 = pm.M(48.0f);
                                                Bitmap createBitmap = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                                                Canvas canvas = new Canvas(createBitmap);
                                                if (e2 == null) {
                                                    e2 = new Paint(3);
                                                    g2 = new RectF();
                                                    Paint paint = new Paint(1);
                                                    f2 = paint;
                                                    intent = intent3;
                                                    try {
                                                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                        Path path = new Path();
                                                        h2 = path;
                                                        str3 = str2;
                                                        i = i6;
                                                        try {
                                                            path.addCircle(M2 / 2, M2 / 2, (M2 / 2) - pm.M(2.0f), Path.Direction.CW);
                                                            h2.toggleInverseFillType();
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            iqbVar = null;
                                                            qe4.g(th, true);
                                                            bitmap2 = bitmap;
                                                            String str8 = "did3_" + G12;
                                                            if (!TextUtils.isEmpty(str3)) {
                                                            }
                                                            Context context2 = a.b;
                                                            wma wmaVar3 = new wma();
                                                            wmaVar3.a = context2;
                                                            wmaVar3.b = str8;
                                                            wmaVar3.e = r12;
                                                            wmaVar3.f = r12;
                                                            wmaVar3.m = i + 1;
                                                            wmaVar3.c = new Intent[]{intent};
                                                            if (oia.s0) {
                                                            }
                                                            if (bitmap2 == null) {
                                                            }
                                                            if (!z) {
                                                            }
                                                            cw6Var = this;
                                                            arrayList2 = arrayList;
                                                            i6 = i + 1;
                                                            iqbVar2 = iqbVar;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        str3 = str2;
                                                        i = i6;
                                                        iqbVar = null;
                                                        qe4.g(th, true);
                                                        bitmap2 = bitmap;
                                                        String str82 = "did3_" + G12;
                                                        if (!TextUtils.isEmpty(str3)) {
                                                        }
                                                        Context context22 = a.b;
                                                        wma wmaVar32 = new wma();
                                                        wmaVar32.a = context22;
                                                        wmaVar32.b = str82;
                                                        wmaVar32.e = r12;
                                                        wmaVar32.f = r12;
                                                        wmaVar32.m = i + 1;
                                                        wmaVar32.c = new Intent[]{intent};
                                                        if (oia.s0) {
                                                        }
                                                        if (bitmap2 == null) {
                                                        }
                                                        if (!z) {
                                                        }
                                                        cw6Var = this;
                                                        arrayList2 = arrayList;
                                                        i6 = i + 1;
                                                        iqbVar2 = iqbVar;
                                                    }
                                                } else {
                                                    intent = intent3;
                                                    str3 = str2;
                                                    i = i6;
                                                }
                                                g2.set(pm.M(2.0f), pm.M(2.0f), pm.M(46.0f), pm.M(46.0f));
                                                iqbVar = null;
                                                try {
                                                    canvas.drawBitmap(bitmap, (Rect) null, g2, e2);
                                                    canvas.drawPath(h2, f2);
                                                    try {
                                                        canvas.setBitmap(null);
                                                    } catch (Exception unused) {
                                                    }
                                                    bitmap2 = createBitmap;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    qe4.g(th, true);
                                                    bitmap2 = bitmap;
                                                    String str822 = "did3_" + G12;
                                                    if (!TextUtils.isEmpty(str3)) {
                                                    }
                                                    Context context222 = a.b;
                                                    wma wmaVar322 = new wma();
                                                    wmaVar322.a = context222;
                                                    wmaVar322.b = str822;
                                                    wmaVar322.e = r12;
                                                    wmaVar322.f = r12;
                                                    wmaVar322.m = i + 1;
                                                    wmaVar322.c = new Intent[]{intent};
                                                    if (oia.s0) {
                                                    }
                                                    if (bitmap2 == null) {
                                                    }
                                                    if (!z) {
                                                    }
                                                    cw6Var = this;
                                                    arrayList2 = arrayList;
                                                    i6 = i + 1;
                                                    iqbVar2 = iqbVar;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                intent = intent3;
                                            }
                                        } else {
                                            intent = intent3;
                                            str3 = str2;
                                            i = i6;
                                            iqbVar = null;
                                            bitmap2 = bitmap;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        intent = intent3;
                                        iqbVar = null;
                                        str3 = str2;
                                        i = i6;
                                        bitmap = iqbVar;
                                        qe4.g(th, true);
                                        bitmap2 = bitmap;
                                        String str8222 = "did3_" + G12;
                                        if (!TextUtils.isEmpty(str3)) {
                                        }
                                        Context context2222 = a.b;
                                        wma wmaVar3222 = new wma();
                                        wmaVar3222.a = context2222;
                                        wmaVar3222.b = str8222;
                                        wmaVar3222.e = r12;
                                        wmaVar3222.f = r12;
                                        wmaVar3222.m = i + 1;
                                        wmaVar3222.c = new Intent[]{intent};
                                        if (oia.s0) {
                                        }
                                        if (bitmap2 == null) {
                                        }
                                        if (!z) {
                                        }
                                        cw6Var = this;
                                        arrayList2 = arrayList;
                                        i6 = i + 1;
                                        iqbVar2 = iqbVar;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    intent = intent3;
                                    iqbVar = null;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                intent = intent3;
                                str3 = str2;
                                i = i6;
                                iqbVar = null;
                            }
                        } else {
                            intent = intent3;
                            str3 = str2;
                            i = i6;
                            iqbVar = null;
                            bitmap2 = null;
                        }
                        String str82222 = "did3_" + G12;
                        String str9 = !TextUtils.isEmpty(str3) ? " " : str3;
                        Context context22222 = a.b;
                        wma wmaVar32222 = new wma();
                        wmaVar32222.a = context22222;
                        wmaVar32222.b = str82222;
                        wmaVar32222.e = str9;
                        wmaVar32222.f = str9;
                        wmaVar32222.m = i + 1;
                        wmaVar32222.c = new Intent[]{intent};
                        if (oia.s0) {
                            eu euVar = new eu(0);
                            euVar.addAll(hashSet3);
                            wmaVar32222.j = euVar;
                        }
                        if (bitmap2 == null) {
                            wmaVar32222.h = IconCompat.c(bitmap2);
                        } else {
                            wmaVar32222.h = IconCompat.d(a.b, R.drawable.shortcut_user);
                        }
                        if (!z) {
                            Context context3 = a.b;
                            if (TextUtils.isEmpty(wmaVar32222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr2 = wmaVar32222.c;
                            if (intentArr2 == null || intentArr2.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            bna.n(context3, wmaVar32222);
                        } else {
                            if (TextUtils.isEmpty(wmaVar32222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr3 = wmaVar32222.c;
                            if (intentArr3 == null || intentArr3.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            arrayList6.add(wmaVar32222);
                            if (arrayList3.contains(str82222)) {
                                bna.A(a.b, arrayList6);
                            } else {
                                bna.a(a.b, arrayList6);
                            }
                            arrayList6.clear();
                        }
                    }
                    fileLocation = null;
                    intent3.putExtra("currentAccount", cw6Var.currentAccount);
                    intent3.setAction("com.tmessages.openchat" + G12);
                    intent3.putExtra("dialogId", G12);
                    intent3.putExtra("hash", oia.o);
                    intent3.addFlags(67108864);
                    if (fileLocation == null) {
                    }
                    String str822222 = "did3_" + G12;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                    Context context222222 = a.b;
                    wma wmaVar322222 = new wma();
                    wmaVar322222.a = context222222;
                    wmaVar322222.b = str822222;
                    wmaVar322222.e = str9;
                    wmaVar322222.f = str9;
                    wmaVar322222.m = i + 1;
                    wmaVar322222.c = new Intent[]{intent};
                    if (oia.s0) {
                    }
                    if (bitmap2 == null) {
                    }
                    if (!z) {
                    }
                } else {
                    String str10 = iqbVar2.title;
                    wsb wsbVar2 = iqbVar2.photo;
                    if (wsbVar2 != null) {
                        TLRPC.FileLocation fileLocation3 = wsbVar2.photo_small;
                        str2 = str10;
                        fileLocation = fileLocation3;
                        intent3.putExtra("currentAccount", cw6Var.currentAccount);
                        intent3.setAction("com.tmessages.openchat" + G12);
                        intent3.putExtra("dialogId", G12);
                        intent3.putExtra("hash", oia.o);
                        intent3.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str8222222 = "did3_" + G12;
                        if (!TextUtils.isEmpty(str3)) {
                        }
                        Context context2222222 = a.b;
                        wma wmaVar3222222 = new wma();
                        wmaVar3222222.a = context2222222;
                        wmaVar3222222.b = str8222222;
                        wmaVar3222222.e = str9;
                        wmaVar3222222.f = str9;
                        wmaVar3222222.m = i + 1;
                        wmaVar3222222.c = new Intent[]{intent};
                        if (oia.s0) {
                        }
                        if (bitmap2 == null) {
                        }
                        if (!z) {
                        }
                    } else {
                        str2 = str10;
                        fileLocation = null;
                        intent3.putExtra("currentAccount", cw6Var.currentAccount);
                        intent3.setAction("com.tmessages.openchat" + G12);
                        intent3.putExtra("dialogId", G12);
                        intent3.putExtra("hash", oia.o);
                        intent3.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str82222222 = "did3_" + G12;
                        if (!TextUtils.isEmpty(str3)) {
                        }
                        Context context22222222 = a.b;
                        wma wmaVar32222222 = new wma();
                        wmaVar32222222.a = context22222222;
                        wmaVar32222222.b = str82222222;
                        wmaVar32222222.e = str9;
                        wmaVar32222222.f = str9;
                        wmaVar32222222.m = i + 1;
                        wmaVar32222222.c = new Intent[]{intent};
                        if (oia.s0) {
                        }
                        if (bitmap2 == null) {
                        }
                        if (!z) {
                        }
                    }
                }
                cw6Var = this;
                arrayList2 = arrayList;
                i6 = i + 1;
                iqbVar2 = iqbVar;
            }
        } catch (Throwable unused2) {
        }
    }

    public final void F1(long j, long j3, xv6 xv6Var) {
        SharedPreferences l = vp1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (xv6Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
        } else {
            l.edit().putString(str, xv6Var.toString()).apply();
            this.U1.k(hash, xv6Var);
        }
    }

    public final void G(long j, long j3, boolean z) {
        bm6 bm6Var = this.x1;
        bm6 bm6Var2 = (bm6) bm6Var.f(j);
        svb svbVar = bm6Var2 != null ? (svb) bm6Var2.f(j3) : null;
        if (svbVar != null) {
            if (z) {
                l5c l5cVar = svbVar.reply_to;
                if (l5cVar != null) {
                    if (l5cVar.reply_to_msg_id == 0) {
                        return;
                    } else {
                        l5cVar.reply_to_msg_id = 0;
                    }
                }
                svbVar.flags &= -2;
                W1(j, j3, svbVar.message, svbVar.entities, null, null, null, 0L, svbVar.no_webpage, true, null);
                return;
            }
            bm6 bm6Var3 = (bm6) bm6Var.f(j);
            if (bm6Var3 != null) {
                bm6Var3.l(j3);
                if (bm6Var3.m() == 0) {
                    bm6Var.l(j);
                }
            }
            bm6 bm6Var4 = this.y1;
            bm6 bm6Var5 = (bm6) bm6Var4.f(j);
            if (bm6Var5 != null) {
                bm6Var5.l(j3);
                if (bm6Var5.m() == 0) {
                    bm6Var4.l(j);
                }
            }
            SharedPreferences sharedPreferences = this.z1;
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                getMessagesController().m5(null);
                getNotificationCenter().k(ws7.r, new Object[0]);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder o = qp8.o(j, "t_", "_");
            o.append(j3);
            SharedPreferences.Editor remove = edit.remove(o.toString());
            StringBuilder o2 = qp8.o(j, "rt_", "_");
            o2.append(j3);
            remove.remove(o2.toString()).commit();
        }
    }

    public final void G0(int i, boolean z) {
        if (!z) {
            g9e g9eVar = new g9e();
            g9eVar.limit = 0;
            g9eVar.masks = i == 1;
            g9eVar.emojis = i == 5;
            getConnectionsManager().sendRequest(g9eVar, new f22(this, i, (byte) 2));
            return;
        }
        int i3 = gg7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
        if (i3 == -1) {
            G0(i, false);
        } else {
            this.f0[i] = i3;
            getNotificationCenter().k(ws7.b1, Integer.valueOf(i));
        }
    }

    public final void G1(swb swbVar) {
        ArrayList<rwb>[] arrayListArr = this.I0;
        int i = 0;
        if (arrayListArr[0] != null) {
            long j = swbVar.document_id;
            int i3 = 0;
            while (i3 < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i3) instanceof swb) && ((swb) arrayListArr[0].get(i3)).document_id == j) {
                    arrayListArr[0].remove(i3);
                    i3--;
                }
                i3++;
            }
            arrayListArr[0].add(0, swbVar);
            while (arrayListArr[0].size() > 50) {
                of4.w(1, arrayListArr[0]);
            }
            ged gedVar = new ged();
            gedVar.hash = this.H0[0];
            gedVar.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new he4((Object) this, i, (Object) gedVar, (byte) 7));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().m5(null);
            getNotificationCenter().k(ws7.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, kzb kzbVar) {
        l();
        if (B0(kzbVar)) {
            kzbVar = null;
        }
        bm6 bm6Var = this.u1;
        if (k((kzb) bm6Var.f(j), kzbVar)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (kzbVar == null) {
            bm6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            bm6Var.k(j, kzbVar);
            try {
                SerializedData serializedData = new SerializedData(kzbVar.getObjectSize());
                kzbVar.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(ws7.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(ws7.U0, new Object[0]);
        getNotificationCenter().k(ws7.V0, new Object[0]);
        getNotificationCenter().k(ws7.W0, new Object[0]);
        getNotificationCenter().k(ws7.X0, new Object[0]);
        getMessagesStorage().a.b(new rv6(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, t05 t05Var) {
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new rv6(this, (byte) 16));
            return;
        }
        i9e i9eVar = new i9e();
        i9eVar.hash = z2 ? 0L : this.a;
        getConnectionsManager().sendRequest(i9eVar, new sy3(this, t05Var, (byte) 28));
    }

    public final void I1(long j, qlb qlbVar) {
        if (qlbVar == null) {
            return;
        }
        this.B1.put(qlbVar.user_id + "_" + j, qlbVar);
        getMessagesStorage().a.b(new ag6((Object) this, (Object) qlbVar, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (nth.n(((v1d) this.m1.get(i)).peer) == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(boolean z) {
        String string;
        long j;
        pwb pwbVar;
        Throwable th;
        SharedPreferences l = vp1.l(new StringBuilder("avatar_constructor"), this.currentAccount, a.b, 0);
        pwb pwbVar2 = null;
        if (z) {
            string = l.getString("profile", null);
            j = l.getLong("profile_last_check", 0L);
        } else {
            string = l.getString("group", null);
            j = l.getLong("group_last_check", 0L);
        }
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                pwbVar = (pwb) owb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    if (z) {
                        this.P1 = pwbVar;
                    } else {
                        this.Q1 = pwbVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    qe4.g(th, true);
                    pwbVar2 = pwbVar;
                    if (pwbVar2 == null) {
                    }
                    pwd pwdVar = new pwd();
                    if (pwbVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(pwdVar, new vj1((Object) this, (Object) l, z, (byte) 7));
                }
            } catch (Throwable th3) {
                pwbVar = null;
                th = th3;
            }
            pwbVar2 = pwbVar;
        }
        if (pwbVar2 == null && System.currentTimeMillis() - j <= 86400000) {
            boolean z2 = n21.a;
            return;
        }
        pwd pwdVar2 = new pwd();
        if (pwbVar2 != null) {
            pwdVar2.hash = pwbVar2.hash;
        }
        getConnectionsManager().sendRequest(pwdVar2, new vj1((Object) this, (Object) l, z, (byte) 7));
    }

    public final void J1(vi7 vi7Var, fac facVar) {
        SQLiteCursor queryFinalized;
        if (vi7Var != null) {
            try {
                if (vi7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + vi7Var.a + " AND tid = " + vi7Var.b, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + vi7Var.a, new Object[0]);
                }
                int intValue = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                queryFinalized.dispose();
                if (intValue < facVar.id || z77.t3(intValue) || z77.t3(facVar.id)) {
                    SQLitePreparedStatement executeFast = vi7Var.b != 0 ? getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)") : getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                    executeFast.requery();
                    z77.G5(facVar);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(facVar.getObjectSize());
                    facVar.serializeToStream(nativeByteBuffer);
                    long j = vi7Var.b;
                    long j3 = vi7Var.a;
                    if (j != 0) {
                        executeFast.bindLong(1, j3);
                        executeFast.bindLong(2, vi7Var.b);
                        executeFast.bindInteger(3, facVar.id);
                        executeFast.bindByteBuffer(4, nativeByteBuffer);
                    } else {
                        executeFast.bindLong(1, j3);
                        executeFast.bindInteger(2, facVar.id);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                    }
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    pm.h3(new qt6(this, vi7Var, facVar));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j == 0) {
            return null;
        }
        Intent intent = new Intent(a.b, (Class<?>) OpenAttachedMenuBotReceiver.class);
        if (!nth.D(j)) {
            return null;
        }
        intent.putExtra("botId", j);
        intent.putExtra("currentAccount", this.currentAccount);
        StringBuilder sb = new StringBuilder("com.tmessages.openshortcutbot");
        int i = OpenAttachedMenuBotReceiver.a;
        sb.append(j);
        intent.setAction(sb.toString());
        intent.addFlags(67108864);
        return intent;
    }

    public final void K0(long j, long j3, boolean z, int i, dc7 dc7Var) {
        if (z) {
            qlb qlbVar = (qlb) this.B1.get(j + "_" + j3);
            if (qlbVar != null) {
                getNotificationCenter().k(ws7.F0, qlbVar, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new tc2(this, j, j3, dc7Var, i, (byte) 1));
    }

    public final void K1(String str, dpd dpdVar, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new l76((Object) this, (Object) dpdVar, (Object) str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
        if (nth.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (nth.D(j)) {
            intent.putExtra("userId", j);
        } else {
            if (!nth.y(j)) {
                return null;
            }
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final qlb L0(long j, long j3) {
        qlb qlbVar;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = qp8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
            qlbVar = null;
        } else {
            qlbVar = qlb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        }
        queryFinalized.dispose();
        return qlbVar;
    }

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        final ArrayList arrayList3 = arrayList != null ? new ArrayList(arrayList) : null;
        getMessagesStorage().a.b(new Runnable() { // from class: fu6
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList4 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                cw6 cw6Var = cw6.this;
                ArrayList arrayList5 = arrayList3;
                boolean z4 = z;
                int i3 = i;
                try {
                    if (arrayList5 == null) {
                        SQLitePreparedStatement executeFast = cw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                        executeFast.requery();
                        executeFast.bindInteger(1, i3);
                        executeFast.bindInteger(2, z4 ? 2 : 1);
                        executeFast.bindInteger(3, z4 ? 1 : 0);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    int i4 = 4;
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        i4 += ((szc) arrayList5.get(i5)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i4);
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList4.size() << 3) + 4);
                    nativeByteBuffer.writeInt32(arrayList5.size());
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        ((szc) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
                    }
                    nativeByteBuffer2.writeInt32(arrayList4.size());
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        nativeByteBuffer2.writeInt64(((Long) arrayList4.get(i7)).longValue());
                    }
                    executeFast2.bindInteger(1, z4 ? 2 : 1);
                    executeFast2.bindByteBuffer(2, nativeByteBuffer);
                    executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                    executeFast2.bindInteger(4, i3);
                    executeFast2.bindLong(5, j3);
                    executeFast2.bindInteger(6, z3 ? 1 : 0);
                    executeFast2.bindInteger(7, z4 ? 1 : 0);
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        });
    }

    public final void M0(vi7 vi7Var, boolean z) {
        fac facVar = (fac) this.D1.get(vi7Var);
        byte b = 0;
        if (facVar != null) {
            getNotificationCenter().k(ws7.I0, facVar, vi7Var);
        } else {
            getMessagesStorage().a.b(new pv6(this, vi7Var, z, b));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new zb7(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (getUserConfig().w || this.A1) {
            return;
        }
        this.A1 = true;
        getConnectionsManager().sendRequest(new e9e((byte) 0), new ys6(this, (byte) 1));
    }

    public final void N1(dpd dpdVar, boolean z) {
        rzc rzcVar;
        rzc rzcVar2;
        if (dpdVar == null || (rzcVar = dpdVar.set) == null) {
            return;
        }
        this.M.k(rzcVar.id, dpdVar);
        if (!TextUtils.isEmpty(dpdVar.set.short_name)) {
            this.R.put(dpdVar.set.short_name.toLowerCase(), dpdVar);
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.K;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    dpd dpdVar2 = (dpd) arrayList.get(i3);
                    if (dpdVar2 != null && (rzcVar2 = dpdVar2.set) != null && rzcVar2.id == dpdVar.set.id) {
                        arrayList.set(i3, dpdVar);
                    }
                }
            }
            i++;
        }
        long j = dpdVar.set.id;
        bm6 bm6Var = this.Q;
        if (bm6Var.d(j)) {
            bm6Var.k(dpdVar.set.id, dpdVar);
        }
        Z1(dpdVar);
        rzc rzcVar3 = dpdVar.set;
        int i4 = rzcVar3.masks ? 1 : rzcVar3.emojis ? 5 : 0;
        if (z) {
            getNotificationCenter().k(ws7.z0, Integer.valueOf(i4), Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i, boolean z) {
        jwd jwdVar;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new hw1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            wwd wwdVar = new wwd();
            wwdVar.hash = jArr[i];
            jwdVar = wwdVar;
        } else if (i == 1) {
            owd owdVar = new owd();
            owdVar.hash = jArr[i];
            jwdVar = owdVar;
        } else {
            jwd jwdVar2 = new jwd();
            jwdVar2.hash = jArr[i];
            jwdVar = jwdVar2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jwdVar, new cv6(this, i, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(boolean z, boolean z2) {
        mae maeVar;
        long j;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        byte b = 0;
        if (z2) {
            getMessagesStorage().a.b(new bt6(this, z, b));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            lae laeVar = new lae();
            long j3 = jArr[1];
            laeVar.hash = j3;
            j = j3;
            maeVar = laeVar;
        } else {
            mae maeVar2 = new mae();
            long j4 = jArr[0];
            maeVar2.hash = j4;
            maeVar = maeVar2;
            j = j4;
        }
        getConnectionsManager().sendRequest(maeVar, new et6(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        getMessagesStorage().a.b(new z80(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, j));
    }

    public final void P(String[] strArr, boolean z) {
        if (strArr != null) {
            byte b = 0;
            for (String str : strArr) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                HashMap hashMap = this.F1;
                if (hashMap.get(str) != null) {
                    return;
                }
                if (z && this.G1.contains(str)) {
                    return;
                }
                hashMap.put(str, Boolean.TRUE);
                getMessagesStorage().a.b(new ut6(this, str, b));
            }
        }
    }

    public final void P0(rzc rzcVar, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new mj6((Object) this, (Object) rzcVar, (byte) 24));
            return;
        }
        fce fceVar = new fce();
        a7c a7cVar = new a7c();
        fceVar.stickerset = a7cVar;
        a7cVar.id = rzcVar.id;
        a7cVar.access_hash = rzcVar.access_hash;
        getConnectionsManager().sendRequest(fceVar, new ys6(this, (byte) 7));
    }

    public final void Q(q6c q6cVar, rjf rjfVar) {
        String z0 = z0(q6cVar);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList.add(rjfVar);
            return;
        }
        arrayList.add(rjfVar);
        fce fceVar = new fce();
        fceVar.stickerset = q6cVar;
        getConnectionsManager().sendRequest(fceVar, new tt6(this, z0, (byte) 1));
    }

    public final void Q0(boolean z) {
        if (this.r1 || !getUserConfig().Z) {
            return;
        }
        if (z) {
            if (this.q1) {
                return;
            }
            this.r1 = true;
            getMessagesStorage().a.b(new rv6(this, (byte) 14));
            this.q1 = true;
            return;
        }
        this.r1 = true;
        g5e g5eVar = new g5e();
        g5eVar.hash = 0L;
        g5eVar.bots_pm = false;
        g5eVar.correspondents = true;
        g5eVar.groups = false;
        g5eVar.channels = false;
        g5eVar.bots_inline = true;
        g5eVar.bots_guestchat = true;
        g5eVar.bots_app = true;
        g5eVar.offset = 0;
        g5eVar.limit = 20;
        getConnectionsManager().sendRequestTyped(g5eVar, new mc((byte) 0), new tw4((Object) this, (byte) 17));
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((v1d) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                l5e l5eVar = new l5e();
                l5eVar.category = w1d.c;
                l5eVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(l5eVar, new mf1((byte) 2));
                getMessagesStorage().a.b(new wu6(this, j, 1));
                getNotificationCenter().k(ws7.V0, new Object[0]);
                return;
            }
        }
    }

    public final void R(ArrayList arrayList, Integer num, boolean z, boolean z2, Runnable runnable) {
        if (arrayList.isEmpty()) {
            runnable.run();
            return;
        }
        ArrayList[] arrayListArr = {u0(5)};
        vu6 vu6Var = new vu6(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 != null && !arrayList2.isEmpty()) || this.H1) {
            vu6Var.run();
            return;
        }
        this.H1 = true;
        boolean[] zArr = new boolean[1];
        pm.h3(new tb5((Object) this, (Object) zArr, (Object) arrayListArr, (Object) vu6Var, (byte) 27));
        pm.i3(new mj6((Object) zArr, (Object) vu6Var, (byte) 23), 900L);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(final long j, final int i, final int i3, final int i4, final int i5, final long j3, int i6, final int i7, final int i8, p99 p99Var, String str) {
        final boolean z;
        lee leeVar;
        if (nth.y(j)) {
            if (gd2.S(this.currentAccount, -j)) {
                z = true;
                if (n21.a) {
                    qe4.b("load media did " + j + " count = " + i + " max_id " + i3 + " type = " + i5 + " cache = " + i6 + " classGuid = " + i7);
                }
                if ((i6 == 0 && TextUtils.isEmpty(str)) || nth.B(j)) {
                    wv6 wv6Var = new wv6(this, i, j, i4, j3, i5, p99Var, i3, i7, i6, z, i8);
                    wi7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(wv6Var);
                    SparseArray sparseArray = messagesStorage.h;
                    ArrayList arrayList = (ArrayList) sparseArray.get(i7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(i7, arrayList);
                    }
                    arrayList.add(wv6Var);
                    return;
                }
                leeVar = new lee();
                leeVar.limit = i;
                if (i4 == 0) {
                    leeVar.offset_id = i4;
                    leeVar.add_offset = -i;
                } else {
                    leeVar.offset_id = i3;
                }
                if (p99Var != null) {
                    leeVar.flags |= 8;
                    leeVar.saved_reaction.add(p99Var.g());
                }
                if (i5 != 0) {
                    leeVar.filter = new wic();
                } else if (i5 == 6) {
                    leeVar.filter = new xic();
                } else if (i5 == 7) {
                    leeVar.filter = new bjc();
                } else if (i5 == 1) {
                    leeVar.filter = new sic();
                } else if (i5 == 2) {
                    leeVar.filter = new zic();
                } else if (i5 == 3) {
                    leeVar.filter = new ajc();
                } else if (i5 == 4) {
                    leeVar.filter = new uic();
                } else if (i5 == 5) {
                    leeVar.filter = new tic();
                } else if (i5 == 8) {
                    leeVar.filter = new yic();
                }
                if (TextUtils.isEmpty(str)) {
                    leeVar.q = str;
                } else {
                    leeVar.q = "";
                }
                leeVar.peer = getMessagesController().n1(j);
                if (j3 != 0) {
                    if (j == getUserConfig().e()) {
                        leeVar.saved_peer_id = getMessagesController().n1(j3);
                        leeVar.flags |= 4;
                    } else {
                        leeVar.top_msg_id = (int) j3;
                        leeVar.flags |= 2;
                    }
                }
                if (leeVar.peer != null) {
                    return;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(leeVar, new RequestDelegate(j, i4, i, i3, i5, j3, i7, z, i8) { // from class: nv6
                    public final /* synthetic */ long b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ byte d;
                    public final /* synthetic */ int e;
                    public final /* synthetic */ int f;
                    public final /* synthetic */ long g;
                    public final /* synthetic */ int h;
                    public final /* synthetic */ int i;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.i = i8;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        if (jxbVar == null) {
                            pnd pndVar = (pnd) tLObject;
                            cw6 cw6Var = cw6.this;
                            gg7 messagesController = cw6Var.getMessagesController();
                            ArrayList<fac> arrayList2 = pndVar.messages;
                            long j4 = this.b;
                            messagesController.u4(arrayList2, j4);
                            ArrayList<fac> arrayList3 = pndVar.messages;
                            int i9 = this.c;
                            boolean z2 = false;
                            if (i9 == 0 ? arrayList3.size() == 0 : arrayList3.size() <= 1) {
                                z2 = true;
                            }
                            cw6Var.x1(pndVar, j4, this.d, this.e, i9, this.f, this.g, 0, this.h, z2, this.i);
                        }
                    }
                }), i7);
                return;
            }
        }
        z = false;
        if (n21.a) {
        }
        if (i6 == 0) {
        }
        leeVar = new lee();
        leeVar.limit = i;
        if (i4 == 0) {
        }
        if (p99Var != null) {
        }
        if (i5 != 0) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        leeVar.peer = getMessagesController().n1(j);
        if (j3 != 0) {
        }
        if (leeVar.peer != null) {
        }
    }

    public final void R1(int i) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c1;
            if (i4 >= arrayList.size()) {
                break;
            }
            if (i == ((z77) arrayList.get(i4)).j1()) {
                this.g1.add((z77) arrayList.remove(i4));
                i4--;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.d1;
            if (i5 >= arrayList2.size()) {
                break;
            }
            if (i == ((z77) arrayList2.get(i5)).j1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((z77) this.e1.get(i3)).j1()) {
                this.e1.remove(i3);
                i3--;
            }
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (((java.lang.System.currentTimeMillis() / 1000) - r0[1].longValue()) > 1800) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList S() {
        boolean z = this.K0[1];
        ArrayList[] arrayListArr = this.I0;
        if (z) {
            if (arrayListArr[1] != null) {
                Long[] lArr = this.J0;
                if (lArr[1] != null) {
                }
            }
            O(1, false);
        } else {
            O(1, true);
        }
        return arrayListArr[1];
    }

    public final void S0() {
        if (this.j1 || this.P0 != 0) {
            return;
        }
        boolean[] zArr = this.b1;
        if (zArr[0] && this.R0 == 0 && zArr[1]) {
            return;
        }
        int i = this.i1;
        this.i1 = this.c1.size();
        this.j1 = true;
        b2(null, this.T0, this.R0, this.W0, 1, this.S0, false, this.X0, this.Y0, false, this.U0);
        this.i1 = i;
    }

    public final void S1(long j) {
        int i = 0;
        for (int i3 = 0; i3 < this.m1.size(); i3++) {
            if (((v1d) this.m1.get(i3)).peer.user_id == j) {
                this.m1.remove(i3);
                getNotificationCenter().k(ws7.U0, new Object[0]);
                l5e l5eVar = new l5e();
                l5eVar.category = w1d.f;
                l5eVar.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new wu6(this, j, i));
                getConnectionsManager().sendRequest(l5eVar, new mf1((byte) 2));
                return;
            }
        }
    }

    public final String T() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = gg7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string == null || (this.r.get(string) == null && !string.startsWith("animated_"))) {
            return ((blb) arrayList.get(0)).reaction;
        }
        this.s = string;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [org.telegram.tgnet.AbstractSerializedData, org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r5v12, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r7v8, types: [org.telegram.tgnet.AbstractSerializedData, org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    public final ArrayList T0(long j, long j3, ArrayList arrayList, boolean z) {
        Object join;
        CharSequence charSequence;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            ArrayList arrayList4 = new ArrayList(arrayList);
            if (j3 != 0) {
                join = new StringBuilder();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Integer num = (Integer) arrayList.get(i);
                    if (join.length() != 0) {
                        join.append(",");
                    }
                    join.append(num);
                }
            } else {
                join = TextUtils.join(",", arrayList);
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            int i3 = 1;
            long j4 = getUserConfig().n;
            ?? r10 = 0;
            ?? queryFinalized = getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT data, mid, date FROM messages_v2 WHERE mid IN (%s) AND uid = %d", join, Long.valueOf(j)), new Object[0]);
            while (queryFinalized.next()) {
                ?? byteBufferValue = queryFinalized.byteBufferValue(r10);
                if (byteBufferValue != 0) {
                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof bcc)) {
                        kvd.b(TLdeserialize, byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i3);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        wi7.d(TLdeserialize, arrayList8, arrayList9, null);
                        arrayList5.add(TLdeserialize);
                        arrayList4.remove(Integer.valueOf(TLdeserialize.id));
                    }
                    byteBufferValue.reuse();
                }
                r10 = 0;
                i3 = 1;
            }
            queryFinalized.dispose();
            if (arrayList4.isEmpty()) {
                charSequence = ",";
            } else {
                SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                Locale locale = Locale.US;
                charSequence = ",";
                ?? r11 = 0;
                ?? queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT data FROM chat_pinned_v2 WHERE uid = " + j + " AND mid IN (" + TextUtils.join(charSequence, arrayList4) + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r11);
                    if (byteBufferValue2 != 0) {
                        fac TLdeserialize2 = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof bcc)) {
                            kvd.b(TLdeserialize2, byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            wi7.d(TLdeserialize2, arrayList8, arrayList9, null);
                            arrayList5.add(TLdeserialize2);
                            arrayList4.remove(Integer.valueOf(TLdeserialize2.id));
                        }
                        byteBufferValue2.reuse();
                    }
                    r11 = 0;
                }
                queryFinalized2.dispose();
            }
            if (arrayList4.isEmpty()) {
                arrayList2 = arrayList9;
            } else if (j3 != 0) {
                u2e u2eVar = new u2e();
                u2eVar.channel = getMessagesController().j1(j3);
                u2eVar.id = gg7.m1(arrayList4);
                arrayList2 = arrayList9;
                getConnectionsManager().sendRequest(u2eVar, new ws6(this, j3, j, arrayList4));
            } else {
                arrayList2 = arrayList9;
                zae zaeVar = new zae();
                zaeVar.id = gg7.m1(arrayList4);
                getConnectionsManager().sendRequest(zaeVar, new ec7((Object) this, j, (Object) arrayList4, (byte) 4));
            }
            if (arrayList5.isEmpty()) {
                return null;
            }
            if (!arrayList8.isEmpty()) {
                getMessagesStorage().o0(arrayList8, arrayList6, false);
            }
            if (arrayList2.isEmpty()) {
                arrayList3 = arrayList7;
            } else {
                arrayList3 = arrayList7;
                getMessagesStorage().T(TextUtils.join(charSequence, arrayList2), arrayList3);
            }
            if (z) {
                return n(arrayList5, arrayList6, arrayList3, true, true);
            }
            n(arrayList5, arrayList6, arrayList3, true, false);
            return null;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new bw4(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final svb U(long j, long j3) {
        bm6 bm6Var = (bm6) this.x1.f(j);
        if (bm6Var == null) {
            return null;
        }
        return (svb) bm6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        bm6 bm6Var = this.t1;
        if (bm6Var.h(j) >= 0) {
            return;
        }
        bm6Var.k(j, Boolean.TRUE);
        final lee leeVar = new lee();
        leeVar.peer = getMessagesController().n1(j);
        leeVar.limit = 40;
        leeVar.offset_id = i;
        leeVar.q = "";
        leeVar.filter = new ric((byte) 5);
        getConnectionsManager().sendRequest(leeVar, new RequestDelegate() { // from class: ev6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                int i4;
                bm6 bm6Var2;
                bm6 bm6Var3;
                cw6 cw6Var = cw6.this;
                cw6Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z = tLObject instanceof pnd;
                int i5 = i3;
                byte b = 1;
                if (z) {
                    pnd pndVar = (pnd) tLObject;
                    bm6 bm6Var4 = new bm6();
                    for (int i6 = 0; i6 < pndVar.users.size(); i6++) {
                        s8d s8dVar = pndVar.users.get(i6);
                        bm6Var4.k(s8dVar.id, s8dVar);
                    }
                    bm6 bm6Var5 = new bm6();
                    for (int i7 = 0; i7 < pndVar.chats.size(); i7++) {
                        iqb iqbVar = pndVar.chats.get(i7);
                        bm6Var5.k(iqbVar.id, iqbVar);
                    }
                    cw6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                    cw6Var.getMessagesController().o4(pndVar.users, false);
                    cw6Var.getMessagesController().h4(pndVar.chats, false);
                    int size = pndVar.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        fac facVar = pndVar.messages.get(i8);
                        if ((facVar instanceof whc) || (facVar instanceof uhc)) {
                            bm6Var2 = bm6Var4;
                            bm6Var3 = bm6Var5;
                        } else {
                            arrayList.add(Integer.valueOf(facVar.id));
                            bm6Var2 = bm6Var4;
                            bm6Var3 = bm6Var5;
                            hashMap.put(Integer.valueOf(facVar.id), new z77(cw6Var.currentAccount, facVar, bm6Var2, bm6Var3, false, false));
                        }
                        i8++;
                        bm6Var4 = bm6Var2;
                        bm6Var5 = bm6Var3;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    r5 = pndVar.messages.size() < leeVar.limit;
                    i4 = Math.max(pndVar.count, pndVar.messages.size());
                } else if (i5 != 0) {
                    arrayList.add(Integer.valueOf(i5));
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                int i9 = i4;
                boolean z2 = r5;
                wi7 messagesStorage = cw6Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.k2(j3, arrayList, true, i9, i, z2, hashMap);
                pm.h3(new cu6(cw6Var, j3, b));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(dpd dpdVar) {
        boolean z;
        boolean z2;
        dpd dpdVar2 = (dpd) this.M.f(dpdVar.set.id);
        String str = (String) this.V.f(dpdVar.set.id);
        if (str != null) {
            this.U.put(str, dpdVar);
            K1(str, dpdVar, (int) (System.currentTimeMillis() / 1000));
        }
        if (dpdVar2 == null) {
            dpdVar2 = (dpd) this.R.get(dpdVar.set.short_name);
        }
        if (dpdVar2 == null) {
            dpdVar2 = (dpd) this.Q.f(dpdVar.set.id);
            if (dpdVar2 != null) {
                z = true;
                if (dpdVar2 == null) {
                    if ("AnimatedEmojies".equals(dpdVar.set.short_name)) {
                        dpdVar2.documents = dpdVar.documents;
                        dpdVar2.packs = dpdVar.packs;
                        dpdVar2.set = dpdVar.set;
                        pm.h3(new xs6(this, dpdVar, (byte) 2));
                        z2 = true;
                    } else {
                        bm6 bm6Var = new bm6();
                        int size = dpdVar.documents.size();
                        for (int i = 0; i < size; i++) {
                            TLRPC.Document document = dpdVar.documents.get(i);
                            bm6Var.k(document.id, document);
                        }
                        int size2 = dpdVar2.documents.size();
                        z2 = false;
                        for (int i3 = 0; i3 < size2; i3++) {
                            TLRPC.Document document2 = (TLRPC.Document) bm6Var.f(dpdVar2.documents.get(i3).id);
                            if (document2 != null) {
                                dpdVar2.documents.set(i3, document2);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            getMessagesStorage().a.b(new xs6(this, dpdVar2, (byte) 3));
                            return;
                        }
                        rzc rzcVar = dpdVar.set;
                        int i4 = rzcVar.masks ? 1 : rzcVar.emojis ? 5 : 0;
                        ArrayList[] arrayListArr = this.K;
                        ArrayList arrayList = arrayListArr[i4];
                        int[] iArr = this.c0;
                        int i5 = iArr[i4];
                        long[] jArr = this.b0;
                        O1(i4, i5, jArr[i4], arrayList);
                        if ("AnimatedEmojies".equals(dpdVar.set.short_name)) {
                            O1(4, iArr[4], jArr[4], arrayListArr[4]);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (dpdVar2 == null) {
        }
    }

    public final xv6 V(long j, long j3) {
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                xv6 xv6Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                xv6 xv6Var2 = new xv6();
                                xv6Var2.a = split[0];
                                xv6Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    xv6Var2.c = Integer.parseInt(split2[0]) != 0;
                                    xv6Var2.d = Float.parseFloat(split2[1]);
                                    xv6Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    xv6Var2.c = Integer.parseInt(split[4]) != 0;
                                    xv6Var2.d = 0.0f;
                                    xv6Var2.e = 1.0f;
                                }
                                xv6Var = xv6Var2;
                            }
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                if (xv6Var != null) {
                    this.U1.k(Long.parseLong(key), xv6Var);
                }
            }
            this.T1 = true;
        }
        return (xv6) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new rv6(this, (byte) 18));
        } else {
            getConnectionsManager().sendRequest(new ewd((byte) 26), new ys6(this, (byte) 8));
        }
    }

    public final void V1(final long j, final long j3, svb svbVar, fac facVar, boolean z) {
        fac facVar2;
        String str;
        l5c l5cVar;
        iqb O0;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(svbVar.message)) {
            l5c l5cVar2 = svbVar.reply_to;
            if (l5cVar2 instanceof n5c) {
                ((n5c) l5cVar2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        gg7 messagesController = getMessagesController();
        bm6 bm6Var = this.x1;
        bm6 bm6Var2 = this.y1;
        if (svbVar == null || (svbVar instanceof uvb)) {
            bm6 bm6Var3 = (bm6) bm6Var.f(j);
            if (bm6Var3 != null) {
                bm6Var3.l(j3);
                if (bm6Var3.m() == 0) {
                    bm6Var.l(j);
                }
            }
            bm6 bm6Var4 = (bm6) bm6Var2.f(j);
            if (bm6Var4 != null) {
                bm6Var4.l(j3);
                if (bm6Var4.m() == 0) {
                    bm6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = qp8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = qp8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            bm6 bm6Var5 = messagesController.W;
            qub qubVar = (qub) bm6Var5.f(j);
            if (qubVar != null && qubVar.top_message == 0) {
                bm6Var5.l(qubVar.id);
                messagesController.y.remove(qubVar);
            }
        } else {
            bm6 bm6Var6 = (bm6) bm6Var.f(j);
            if (bm6Var6 == null) {
                bm6Var6 = new bm6();
                bm6Var.k(j, bm6Var6);
            }
            bm6Var6.k(j3, svbVar);
            if (j3 == 0) {
                messagesController.j4(j, svbVar);
            }
            try {
                SerializedData serializedData = new SerializedData(svbVar.getObjectSize());
                svbVar.serializeToStream(serializedData);
                if (j3 == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        bm6 bm6Var7 = (bm6) bm6Var2.f(j);
        s8d s8dVar = null;
        if (facVar != null || svbVar == null || svbVar.reply_to == null) {
            if (svbVar != null && svbVar.reply_to == null) {
                facVar2 = null;
            }
            facVar2 = facVar;
        } else {
            if (bm6Var7 != null) {
                facVar2 = (fac) bm6Var7.f(j3);
            }
            facVar2 = facVar;
        }
        if (facVar2 == null) {
            if (bm6Var7 != null) {
                bm6Var7.l(j3);
                if (bm6Var7.m() == 0) {
                    bm6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = qp8.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (bm6Var7 == null) {
                bm6Var7 = new bm6();
                bm6Var2.k(j, bm6Var7);
            }
            bm6Var7.k(j3, facVar2);
            try {
                SerializedData serializedData2 = new SerializedData(facVar2.getObjectSize());
                facVar2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (svbVar != null && (l5cVar = svbVar.reply_to) != null && l5cVar.reply_to_msg_id != 0 && (facVar2 == null || ((facVar2.reply_to instanceof jhc) && facVar2.replyMessage == null))) {
                    final long m = (l5cVar.flags & 2) != 0 ? nth.m(l5cVar.reply_to_peer_id) : j;
                    if (nth.D(m)) {
                        s8dVar = getMessagesController().b2(Long.valueOf(m));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-m));
                    }
                    if (s8dVar != null || O0 != null) {
                        final long j4 = gd2.T(O0) ? O0.id : 0L;
                        final int i = svbVar.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() { // from class: kt6
                            @Override // java.lang.Runnable
                            public final void run() {
                                fac facVar3;
                                NativeByteBuffer byteBufferValue;
                                final cw6 cw6Var = cw6.this;
                                int i3 = i;
                                long j5 = m;
                                try {
                                    SQLiteDatabase sQLiteDatabase = cw6Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    fac facVar4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            facVar3 = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            kvd.b(facVar3, byteBufferValue2, cw6Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            facVar3 = null;
                                        }
                                        if (facVar3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            bm6 bm6Var8 = new bm6();
                                            bm6 bm6Var9 = new bm6();
                                            try {
                                                ihc ihcVar = facVar3.reply_to;
                                                if (ihcVar != null && ihcVar.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        facVar3.replyMessage = TLdeserialize;
                                                        kvd.b(TLdeserialize, byteBufferValue, cw6Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        fac facVar5 = facVar3.replyMessage;
                                                        if (facVar5 != null) {
                                                            wi7.d(facVar5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (facVar3.replyMessage == null) {
                                                        wi7.c(facVar3, bm6Var8, bm6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                cw6Var.getMessagesStorage().p(e4, true);
                                            }
                                            cw6Var.getMessagesStorage().P0(bm6Var8, bm6Var9, arrayList, arrayList2, 0);
                                        }
                                        facVar4 = facVar3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j3;
                                    if (facVar4 != null) {
                                        pm.h3(new k50((Object) cw6Var, j6, j7, (Object) facVar4, (byte) 7));
                                        return;
                                    }
                                    long j8 = j4;
                                    if (j8 == 0) {
                                        zae zaeVar = new zae();
                                        zaeVar.id.add(gg7.l1(i3));
                                        final byte b = 1;
                                        cw6Var.getConnectionsManager().sendRequest(zaeVar, new RequestDelegate() { // from class: du6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, jxb jxbVar) {
                                                fac facVar6;
                                                fac facVar7;
                                                switch (b) {
                                                    case 0:
                                                        if (jxbVar == null) {
                                                            pnd pndVar = (pnd) tLObject;
                                                            if (!pndVar.messages.isEmpty() && (facVar6 = pndVar.messages.get(0)) != null) {
                                                                pm.h3(new k50((Object) cw6Var, j6, j7, (Object) facVar6, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        if (jxbVar == null) {
                                                            pnd pndVar2 = (pnd) tLObject;
                                                            if (!pndVar2.messages.isEmpty() && (facVar7 = pndVar2.messages.get(0)) != null) {
                                                                pm.h3(new k50((Object) cw6Var, j6, j7, (Object) facVar7, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    u2e u2eVar = new u2e();
                                    u2eVar.channel = cw6Var.getMessagesController().j1(j8);
                                    u2eVar.id.add(gg7.l1(i3));
                                    final byte b3 = 0;
                                    cw6Var.getConnectionsManager().sendRequest(u2eVar, new RequestDelegate() { // from class: du6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            fac facVar6;
                                            fac facVar7;
                                            switch (b3) {
                                                case 0:
                                                    if (jxbVar == null) {
                                                        pnd pndVar = (pnd) tLObject;
                                                        if (!pndVar.messages.isEmpty() && (facVar6 = pndVar.messages.get(0)) != null) {
                                                            pm.h3(new k50((Object) cw6Var, j6, j7, (Object) facVar6, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (jxbVar == null) {
                                                        pnd pndVar2 = (pnd) tLObject;
                                                        if (!pndVar2.messages.isEmpty() && (facVar7 = pndVar2.messages.get(0)) != null) {
                                                            pm.h3(new k50((Object) cw6Var, j6, j7, (Object) facVar7, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } catch (Exception e5) {
                                    qe4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(ws7.Y0, Long.valueOf(j));
            }
        }
    }

    public final TLRPC.Document W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            dpd dpdVar = (dpd) u0.get(i);
            int size2 = dpdVar.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qzc qzcVar = dpdVar.packs.get(i3);
                if (!qzcVar.documents.isEmpty() && TextUtils.equals(qzcVar.emoticon, replace)) {
                    return (TLRPC.Document) this.L[4].f(qzcVar.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new rv6(this, (byte) 15));
            return;
        }
        l9e l9eVar = new l9e();
        l9eVar.hash = num != null ? num.intValue() : this.f;
        getConnectionsManager().sendRequest(l9eVar, new ys6(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x023a, code lost:
    
        if (r10.b != r14.b) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024c, code lost:
    
        if (r0.rejected == r8.rejected) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f3, code lost:
    
        if (r0.reply_to_msg_id == r10.reply_to_msg_id) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ed, code lost:
    
        if ((r8 == r14 ? true : (r8 == null || r14 == null) ? false : android.text.TextUtils.equals(kp9.i(r8, null), kp9.i(r14, null))) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0208, code lost:
    
        if (r0.story_id != r10.story_id) goto L162;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(long j, long j3, CharSequence charSequence, ArrayList arrayList, fac facVar, nu1 nu1Var, b1d b1dVar, long j4, boolean z, boolean z2, trc trcVar) {
        l5c l5cVar;
        boolean equals;
        fac facVar2 = (getMessagesController().z2(j) && j3 == 0) ? null : facVar;
        svb uvbVar = (TextUtils.isEmpty(charSequence) && facVar2 == null && trcVar == null) ? new uvb() : new tvb();
        uvbVar.rich_message = trcVar;
        uvbVar.date = (int) (System.currentTimeMillis() / 1000);
        uvbVar.message = charSequence == null ? "" : charSequence.toString();
        uvbVar.no_webpage = z;
        if (j4 != 0) {
            uvbVar.flags |= 128;
            uvbVar.effect = j4;
        }
        if (facVar2 != null) {
            n5c n5cVar = new n5c();
            uvbVar.reply_to = n5cVar;
            uvbVar.flags |= 16;
            n5cVar.reply_to_msg_id = facVar2.id;
            if (nu1Var != null) {
                boolean z3 = nu1Var.m;
                if (z3) {
                    ArrayList arrayList2 = nu1Var.n;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        uvbVar.reply_to.quote_rich = new ArrayList<>(nu1Var.n);
                        l5c l5cVar2 = uvbVar.reply_to;
                        l5cVar2.flags |= 16;
                        l5cVar2.quote_offset = z3 ? nu1Var.o : nu1Var.b;
                    }
                } else {
                    String str = nu1Var.i;
                    n5cVar.quote_text = str;
                    if (str != null) {
                        n5cVar.flags |= 20;
                        n5cVar.quote_offset = nu1Var.b;
                    }
                    ArrayList<fec> arrayList3 = nu1Var.j;
                    n5cVar.quote_entities = arrayList3;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        uvbVar.reply_to.quote_entities = new ArrayList<>(uvbVar.reply_to.quote_entities);
                        uvbVar.reply_to.flags |= 8;
                    }
                }
                z77 z77Var = nu1Var.a;
                if (z77Var != null && z77Var.k != null) {
                    bnc C1 = getMessagesController().C1(j);
                    bnc bncVar = nu1Var.a.k.peer_id;
                    if (!z77.L5(C1, bncVar)) {
                        l5c l5cVar3 = uvbVar.reply_to;
                        l5cVar3.flags |= 2;
                        l5cVar3.reply_to_peer_id = getMessagesController().p1(bncVar);
                    }
                }
            } else if (j != z77.E0(facVar2)) {
                l5c l5cVar4 = uvbVar.reply_to;
                l5cVar4.flags |= 2;
                l5cVar4.reply_to_peer_id = getMessagesController().p1(getMessagesController().C1(z77.E0(facVar2)));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            uvbVar.entities = arrayList;
            uvbVar.flags |= 8;
        }
        iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(-j));
        if (gd2.p0(O0) && gd2.A(this.currentAccount, O0, 24)) {
            uvbVar.flags |= 16;
            l5c l5cVar5 = uvbVar.reply_to;
            if (l5cVar5 == null) {
                t5c t5cVar = new t5c();
                uvbVar.reply_to = t5cVar;
                t5cVar.monoforum_peer_id = getMessagesController().n1(j3);
            } else {
                l5cVar5.monoforum_peer_id = getMessagesController().n1(j3);
                uvbVar.reply_to.flags |= 32;
            }
        }
        if (b1dVar != null) {
            uvbVar.suggested_post = b1dVar;
        }
        bm6 bm6Var = (bm6) this.x1.f(j);
        svb svbVar = bm6Var == null ? null : (svb) bm6Var.f(j3);
        if (!z2) {
            if (svbVar != null) {
                if (svbVar.message.equals(uvbVar.message)) {
                    l5c l5cVar6 = svbVar.reply_to;
                    l5c l5cVar7 = uvbVar.reply_to;
                    if (l5cVar6 != l5cVar7) {
                        boolean z4 = l5cVar6 instanceof n5c;
                        if (z4 == (l5cVar7 instanceof n5c)) {
                            if (z4) {
                                if (z77.K5(l5cVar6.reply_to_peer_id, l5cVar7.reply_to_peer_id) && TextUtils.equals(l5cVar6.quote_text, l5cVar7.quote_text)) {
                                    ArrayList<urc> arrayList4 = l5cVar6.quote_rich;
                                    if (arrayList4 != null || l5cVar7.quote_rich != null) {
                                        ArrayList<urc> arrayList5 = l5cVar7.quote_rich;
                                    }
                                }
                            } else if (l5cVar6 instanceof u5c) {
                                if (z77.K5(l5cVar6.peer, l5cVar7.peer)) {
                                }
                            }
                        }
                    }
                    b1d b1dVar2 = svbVar.suggested_post;
                    b1d b1dVar3 = uvbVar.suggested_post;
                    if (b1dVar2 != b1dVar3) {
                        if ((b1dVar2 == null) == (b1dVar3 == null)) {
                            xxc xxcVar = b1dVar2.price;
                            xxc xxcVar2 = b1dVar3.price;
                            wk m = wk.m(xxcVar);
                            wk m2 = wk.m(xxcVar2);
                            if (m != m2) {
                                if (m != null) {
                                    if (m2 != null) {
                                        if (m.a == m2.a) {
                                        }
                                    }
                                }
                                if (b1dVar2.schedule_date == b1dVar3.schedule_date) {
                                    if (b1dVar2.accepted == b1dVar3.accepted) {
                                    }
                                }
                            }
                        }
                    }
                    trc trcVar2 = svbVar.rich_message;
                    trc trcVar3 = uvbVar.rich_message;
                    if (trcVar2 == trcVar3) {
                        equals = true;
                    } else {
                        if ((trcVar2 == null) == (trcVar3 == null)) {
                            try {
                                SerializedData serializedData = new SerializedData(trcVar2.getObjectSize());
                                SerializedData serializedData2 = new SerializedData(trcVar3.getObjectSize());
                                trcVar2.serializeToStream(serializedData);
                                trcVar3.serializeToStream(serializedData2);
                                equals = Arrays.equals(serializedData.toByteArray(), serializedData2.toByteArray());
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        }
                        equals = false;
                    }
                    if (equals && svbVar.no_webpage == uvbVar.no_webpage && svbVar.effect == uvbVar.effect) {
                        return;
                    }
                }
            } else if (TextUtils.isEmpty(uvbVar.message) && (((l5cVar = uvbVar.reply_to) == null || l5cVar.reply_to_msg_id == 0) && uvbVar.effect == 0 && uvbVar.rich_message == null && uvbVar.suggested_post == null)) {
                return;
            }
        }
        V1(j, j3, uvbVar, facVar2, false);
        if (j3 == 0 || gd2.c0(O0) || gd2.p0(O0)) {
            if (!nth.B(j)) {
                iee ieeVar = new iee();
                ieeVar.entities = new ArrayList<>();
                ieeVar.peer = getMessagesController().n1(j);
                ieeVar.message = uvbVar.message;
                ieeVar.no_webpage = uvbVar.no_webpage;
                ieeVar.reply_to = uvbVar.reply_to;
                ieeVar.suggested_post = uvbVar.suggested_post;
                ieeVar.entities = uvbVar.entities;
                trc trcVar4 = uvbVar.rich_message;
                if (trcVar4 != null) {
                    x5c x5cVar = new x5c();
                    x5cVar.rtl = trcVar4.rtl;
                    x5cVar.blocks = new ArrayList<>(trcVar4.blocks.size());
                    for (int i = 0; i < trcVar4.blocks.size(); i++) {
                        x5cVar.blocks.add(hba.x0(trcVar4.blocks.get(i)));
                    }
                    ArrayList<TLRPC.Photo> arrayList6 = trcVar4.photos;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        for (int i3 = 0; i3 < trcVar4.photos.size(); i3++) {
                            TLRPC.Photo photo = trcVar4.photos.get(i3);
                            x4c x4cVar = new x4c((byte) 0);
                            x4cVar.id = photo.id;
                            x4cVar.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            x4cVar.file_reference = bArr;
                            x5cVar.photos.add(x4cVar);
                        }
                        x5cVar.flags |= 4;
                    }
                    ArrayList<TLRPC.Document> arrayList7 = trcVar4.documents;
                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                        for (int i4 = 0; i4 < trcVar4.documents.size(); i4++) {
                            TLRPC.Document document = trcVar4.documents.get(i4);
                            d1c d1cVar = new d1c((byte) 0);
                            d1cVar.id = document.id;
                            d1cVar.access_hash = document.access_hash;
                            byte[] bArr2 = document.file_reference;
                            if (bArr2 == null) {
                                bArr2 = new byte[0];
                            }
                            d1cVar.file_reference = bArr2;
                            x5cVar.documents.add(d1cVar);
                        }
                        x5cVar.flags |= 8;
                    }
                    ieeVar.rich_message = x5cVar;
                }
                if ((uvbVar.flags & 128) != 0) {
                    ieeVar.effect = uvbVar.effect;
                    ieeVar.flags |= 128;
                }
                getConnectionsManager().sendRequest(ieeVar, new mf1((byte) 2));
            }
            getMessagesController().m5(null);
            getNotificationCenter().k(ws7.r, new Object[0]);
        }
    }

    public final void X(String[] strArr, String str, boolean z, zv6 zv6Var, boolean z2) {
        Y(strArr, str, z, zv6Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final zv6 zv6Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (TextUtils.isEmpty(str) || strArr == null) {
            zv6Var.c(null, new ArrayList());
        } else {
            final ArrayList arrayList = new ArrayList(wx3.i);
            getMessagesStorage().a.b(new Runnable() { // from class: nu6
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:79:0x0168  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x017b  */
                /* JADX WARN: Type inference failed for: r6v1 */
                /* JADX WARN: Type inference failed for: r6v2 */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r6v8, types: [org.telegram.SQLite.SQLiteCursor] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    ArrayList arrayList2;
                    String str2;
                    SQLiteCursor queryFinalized;
                    cw6 cw6Var = cw6.this;
                    String[] strArr2 = strArr;
                    zv6 zv6Var2 = zv6Var;
                    ArrayList arrayList3 = new ArrayList();
                    HashMap hashMap = new HashMap();
                    boolean z6 = false;
                    String str3 = null;
                    for (String str4 : strArr2) {
                        try {
                            arrayList2 = cw6Var.getMessagesStorage().b.queryFinalized("SELECT alias FROM emoji_keywords_info_v2 WHERE lang = ?", str4);
                            if (arrayList2.next()) {
                                str3 = arrayList2.stringValue(0);
                            }
                            arrayList2.dispose();
                            if (str3 != null) {
                                z6 = true;
                            }
                        } catch (Exception e) {
                            e = e;
                            arrayList2 = arrayList3;
                        }
                    }
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        qe4.g(e, true);
                        Collections.sort(arrayList2, new bw4(arrayList, (byte) 2));
                        if (z2) {
                        }
                    }
                    if (!z6) {
                        pm.h3(new tb5(cw6Var, strArr2, zv6Var2, arrayList3, (byte) 28));
                        return;
                    }
                    arrayList2 = arrayList3;
                    boolean z7 = z4;
                    String str5 = str;
                    if (z7) {
                        int[] iArr = new int[1];
                        ArrayList j = wx3.j(str5, iArr);
                        if (iArr[0] > 0) {
                            for (int i = 0; i < j.size(); i++) {
                                String charSequence = ((ux3) j.get(i)).c.toString();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= arrayList2.size()) {
                                        yv6 yv6Var = new yv6();
                                        yv6Var.a = charSequence;
                                        yv6Var.b = "";
                                        arrayList2.add(yv6Var);
                                        break;
                                    }
                                    if (!TextUtils.equals(((yv6) arrayList2.get(i3)).a, charSequence)) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    String lowerCase = str5.toLowerCase();
                    for (int i4 = 0; i4 < 2; i4++) {
                        if (i4 == 1) {
                            String S0 = rf6.D0().S0(lowerCase, false, false);
                            if (!S0.equals(lowerCase)) {
                                lowerCase = S0;
                            }
                        }
                        StringBuilder sb = new StringBuilder(lowerCase);
                        int length = sb.length();
                        while (true) {
                            if (length <= 0) {
                                str2 = null;
                                break;
                            }
                            length--;
                            char charAt = (char) (sb.charAt(length) + 1);
                            sb.setCharAt(length, charAt);
                            if (charAt != 0) {
                                str2 = sb.toString();
                                break;
                            }
                        }
                        if (z) {
                            queryFinalized = cw6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword = ?", lowerCase);
                        } else if (str2 != null) {
                            queryFinalized = cw6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword >= ? AND keyword < ?", lowerCase, str2);
                        } else {
                            lowerCase = lowerCase + "%";
                            queryFinalized = cw6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword LIKE ?", lowerCase);
                        }
                        while (queryFinalized.next()) {
                            String replace = queryFinalized.stringValue(0).replace("️", "");
                            if (hashMap.get(replace) == null) {
                                hashMap.put(replace, Boolean.TRUE);
                                yv6 yv6Var2 = new yv6();
                                yv6Var2.a = replace;
                                yv6Var2.b = queryFinalized.stringValue(1);
                                arrayList2.add(yv6Var2);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    Collections.sort(arrayList2, new bw4(arrayList, (byte) 2));
                    if (z2) {
                        pm.h3(new yu6(zv6Var2, arrayList2, str3, (byte) 1));
                    } else {
                        cw6Var.R(arrayList2, num, z3, z5, new yu6(zv6Var2, arrayList2, str3, (byte) 0));
                    }
                }
            });
        }
    }

    public final void Y0(boolean z) {
        if (this.L1) {
            return;
        }
        if (!this.M1 || z) {
            final byte b = 0;
            final SharedPreferences l = vp1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
            final SharedPreferences l2 = vp1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
            this.I1.clear();
            this.J1.clear();
            this.I1.addAll(X0(l));
            this.J1.addAll(X0(l2));
            final byte b3 = 1;
            this.L1 = true;
            this.M1 = true;
            final boolean[] zArr = new boolean[2];
            pbe pbeVar = new pbe();
            pbeVar.hash = l.getLong("hash", 0L);
            pbeVar.limit = 50;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(pbeVar, new RequestDelegate(this) { // from class: jv6
                public final /* synthetic */ cw6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (b) {
                        case 0:
                            final byte b4 = 1;
                            final cw6 cw6Var = this.b;
                            final SharedPreferences sharedPreferences = l;
                            final boolean[] zArr2 = zArr;
                            pm.h3(new Runnable() { // from class: ov6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    boolean[] zArr3 = zArr2;
                                    SharedPreferences sharedPreferences2 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    cw6 cw6Var2 = cw6Var;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList = cw6Var2.J1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar = (fod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(fodVar.reactions);
                                                cw6.X1(sharedPreferences2, fodVar.hash, fodVar.reactions);
                                            }
                                            zArr3[1] = true;
                                            if (zArr3[0]) {
                                                cw6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = cw6Var2.I1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar2 = (fod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(fodVar2.reactions);
                                                cw6.X1(sharedPreferences2, fodVar2.hash, fodVar2.reactions);
                                            }
                                            zArr3[0] = true;
                                            if (zArr3[1]) {
                                                cw6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 0;
                            final cw6 cw6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l;
                            final boolean[] zArr3 = zArr;
                            pm.h3(new Runnable() { // from class: ov6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    cw6 cw6Var22 = cw6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = cw6Var22.J1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar = (fod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(fodVar.reactions);
                                                cw6.X1(sharedPreferences22, fodVar.hash, fodVar.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                cw6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = cw6Var22.I1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar2 = (fod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(fodVar2.reactions);
                                                cw6.X1(sharedPreferences22, fodVar2.hash, fodVar2.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                cw6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            ice iceVar = new ice();
            iceVar.hash = l2.getLong("hash", 0L);
            iceVar.limit = 100;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(iceVar, new RequestDelegate(this) { // from class: jv6
                public final /* synthetic */ cw6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (b3) {
                        case 0:
                            final byte b4 = 1;
                            final cw6 cw6Var = this.b;
                            final SharedPreferences sharedPreferences = l2;
                            final boolean[] zArr2 = zArr;
                            pm.h3(new Runnable() { // from class: ov6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    boolean[] zArr32 = zArr2;
                                    SharedPreferences sharedPreferences22 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    cw6 cw6Var22 = cw6Var;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = cw6Var22.J1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar = (fod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(fodVar.reactions);
                                                cw6.X1(sharedPreferences22, fodVar.hash, fodVar.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                cw6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = cw6Var22.I1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar2 = (fod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(fodVar2.reactions);
                                                cw6.X1(sharedPreferences22, fodVar2.hash, fodVar2.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                cw6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 0;
                            final cw6 cw6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l2;
                            final boolean[] zArr3 = zArr;
                            pm.h3(new Runnable() { // from class: ov6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    cw6 cw6Var22 = cw6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = cw6Var22.J1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar = (fod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(fodVar.reactions);
                                                cw6.X1(sharedPreferences22, fodVar.hash, fodVar.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                cw6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = cw6Var22.I1;
                                            if (jxbVar2 == null && (tLObject2 instanceof fod)) {
                                                fod fodVar2 = (fod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(fodVar2.reactions);
                                                cw6.X1(sharedPreferences22, fodVar2.hash, fodVar2.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                cw6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
    }

    public final void Y1(bm6 bm6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new gi((Object) this, z, (Object) arrayList, (Object) bm6Var, (byte) 25));
    }

    public final ArrayList Z(CharSequence[] charSequenceArr, boolean z, boolean z2) {
        int i;
        boolean z3;
        int i3;
        int i4;
        ArrayList arrayList = null;
        if (charSequenceArr[0] == null) {
            return null;
        }
        int i5 = -1;
        int i6 = -1;
        boolean z4 = false;
        int i7 = 0;
        while (true) {
            if (!z2) {
                break;
            }
            int indexOf = TextUtils.indexOf(charSequenceArr[0], !z4 ? "`" : "```", i7);
            if (indexOf == i5) {
                break;
            }
            if (i6 == i5) {
                z4 = charSequenceArr[0].length() - indexOf > 2 && charSequenceArr[0].charAt(indexOf + 1) == '`' && charSequenceArr[0].charAt(indexOf + 2) == '`';
                i6 = indexOf;
                i7 = indexOf + (z4 ? 3 : 1);
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i8 = (z4 ? 3 : 1) + indexOf; i8 < charSequenceArr[0].length() && charSequenceArr[0].charAt(i8) == '`'; i8++) {
                    indexOf++;
                }
                int i9 = (z4 ? 3 : 1) + indexOf;
                if (z4) {
                    char charAt = i6 > 0 ? charSequenceArr[0].charAt(i6 - 1) : (char) 0;
                    int i10 = (charAt == ' ' || charAt == '\n') ? 1 : 0;
                    int i11 = i6 + 3;
                    int indexOf2 = TextUtils.indexOf(charSequenceArr[0], '\n', i11);
                    String str = "";
                    String substring = (indexOf2 < 0 || indexOf2 - i11 <= 0) ? "" : charSequenceArr[0].toString().substring(i11, indexOf2);
                    CharSequence h22 = h2(0, i6 - i10, charSequenceArr[0]);
                    int length = substring.length() + i11 + (!substring.isEmpty());
                    if (length >= 0 && length < charSequenceArr[0].length() && length <= indexOf) {
                        CharSequence h23 = h2(length, indexOf, charSequenceArr[0]);
                        int i12 = indexOf + 3;
                        char charAt2 = i12 < charSequenceArr[0].length() ? charSequenceArr[0].charAt(i12) : (char) 0;
                        CharSequence charSequence = charSequenceArr[0];
                        CharSequence h24 = h2(i12 + ((charAt2 == ' ' || charAt2 == '\n') ? 1 : 0), charSequence.length(), charSequence);
                        if (h22.length() != 0) {
                            h22 = pm.C(h22, "\n");
                        } else {
                            i10 = 1;
                        }
                        if (h24.length() > 0 && h24.charAt(0) != '\n') {
                            h24 = pm.C("\n", h24);
                        }
                        if (h23.length() <= 0 || h23.charAt(h23.length() - 1) != '\n') {
                            i4 = 0;
                        } else {
                            h23 = h2(0, h23.length() - 1, h23);
                            i4 = 1;
                        }
                        if (!TextUtils.isEmpty(h23)) {
                            if (h23.length() > 1 && h23.charAt(0) == '\n') {
                                h23 = h23.subSequence(1, h23.length());
                                indexOf--;
                            }
                            charSequenceArr[0] = pm.C(h22, h23, h24);
                            yec yecVar = new yec();
                            int i13 = i10 ^ 1;
                            yecVar.offset = i6 + i13;
                            yecVar.length = ((((indexOf - i6) - 3) - (substring.length() + (!substring.isEmpty()))) + i13) - i4;
                            if (!TextUtils.isEmpty(substring) && substring.trim().length() != 0) {
                                str = substring;
                            }
                            yecVar.language = str;
                            arrayList.add(yecVar);
                            i9 -= 6;
                        }
                        i7 = i9;
                        z4 = false;
                        i5 = -1;
                        i6 = -1;
                    }
                    i7 = i9;
                    i5 = -1;
                } else {
                    int i14 = i6 + 1;
                    if (i14 != indexOf) {
                        CharSequence charSequence2 = charSequenceArr[0];
                        if (!(charSequence2 instanceof Spanned) || ((qk2[]) ((Spanned) charSequence2).getSpans(Utilities.j(i6, charSequence2.length(), 0), Utilities.j(i14, charSequenceArr[0].length(), 0), qk2.class)).length <= 0) {
                            CharSequence h25 = h2(0, i6, charSequenceArr[0]);
                            CharSequence h26 = h2(i14, indexOf, charSequenceArr[0]);
                            CharSequence charSequence3 = charSequenceArr[0];
                            charSequenceArr[0] = pm.C(h25, h26, h2(indexOf + 1, charSequence3.length(), charSequence3));
                            mec mecVar = new mec();
                            mecVar.offset = i6;
                            mecVar.length = (indexOf - i6) - 1;
                            arrayList.add(mecVar);
                            i9 -= 2;
                        } else {
                            i7 = i9;
                            i5 = -1;
                        }
                    }
                    i7 = i9;
                    z4 = false;
                    i5 = -1;
                    i6 = -1;
                }
            }
        }
        if (i6 != i5 && z4) {
            CharSequence h27 = h2(0, i6, charSequenceArr[0]);
            CharSequence charSequence4 = charSequenceArr[0];
            charSequenceArr[0] = pm.C(h27, h2(i6 + 2, charSequence4.length(), charSequence4));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            mec mecVar2 = new mec();
            mecVar2.offset = i6;
            mecVar2.length = 1;
            arrayList.add(mecVar2);
        }
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence5;
            rte[] rteVarArr = (rte[]) spanned.getSpans(0, charSequence5.length(), rte.class);
            if (rteVarArr != null && rteVarArr.length > 0) {
                for (rte rteVar : rteVarArr) {
                    int spanStart = spanned.getSpanStart(rteVar);
                    int spanEnd = spanned.getSpanEnd(rteVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (0; i3 < size; i3 + 1) {
                                fec fecVar = (fec) arrayList.get(i3);
                                int i15 = fecVar.offset;
                                i3 = (i15 <= spanStart || i15 + fecVar.length > spanEnd) ? i3 + 1 : 0;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(rteVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            hff[] hffVarArr = (hff[]) spanned.getSpans(0, charSequenceArr[0].length(), hff.class);
            if (hffVarArr != null && hffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i16 = 0; i16 < hffVarArr.length; i16++) {
                    gec gecVar = new gec();
                    gg7 messagesController = getMessagesController();
                    gecVar.user_id = messagesController.u1(messagesController.b2(Utilities.B(hffVarArr[i16].getURL())));
                    gecVar.offset = spanned.getSpanStart(hffVarArr[i16]);
                    gecVar.length = Math.min(spanned.getSpanEnd(hffVarArr[i16]), charSequenceArr[0].length()) - gecVar.offset;
                    if (charSequenceArr[0].charAt((r10 + r7) - 1) == ' ') {
                        gecVar.length--;
                    }
                    arrayList.add(gecVar);
                }
            }
            gff[] gffVarArr = (gff[]) spanned.getSpans(0, charSequenceArr[0].length(), gff.class);
            if (gffVarArr != null && gffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i17 = 0; i17 < gffVarArr.length; i17++) {
                    bfc bfcVar = new bfc();
                    bfcVar.offset = spanned.getSpanStart(gffVarArr[i17]);
                    bfcVar.length = Math.min(spanned.getSpanEnd(gffVarArr[i17]), charSequenceArr[0].length()) - bfcVar.offset;
                    bfcVar.url = gffVarArr[i17].getURL();
                    arrayList.add(bfcVar);
                    qte qteVar = gffVarArr[i17].a;
                    if (qteVar != null) {
                        int i18 = qteVar.a;
                        int i19 = bfcVar.offset;
                        e(i18, i19, bfcVar.length + i19, arrayList);
                    }
                }
            }
            pn[] pnVarArr = (pn[]) spanned.getSpans(0, charSequenceArr[0].length(), pn.class);
            if (pnVarArr != null && pnVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (pn pnVar : pnVarArr) {
                    if (pnVar != null) {
                        try {
                            nec necVar = new nec();
                            necVar.offset = spanned.getSpanStart(pnVar);
                            necVar.length = Math.min(spanned.getSpanEnd(pnVar), charSequenceArr[0].length()) - necVar.offset;
                            necVar.document_id = pnVar.getDocumentId();
                            necVar.document = pnVar.document;
                            arrayList.add(necVar);
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                }
            }
            qk2[] qk2VarArr = (qk2[]) spanned.getSpans(0, charSequenceArr[0].length(), qk2.class);
            if (qk2VarArr != null && qk2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (qk2 qk2Var : qk2VarArr) {
                    if (qk2Var != null) {
                        try {
                            yec yecVar2 = new yec();
                            yecVar2.offset = spanned.getSpanStart(qk2Var);
                            yecVar2.length = Math.min(spanned.getSpanEnd(qk2Var), charSequenceArr[0].length()) - yecVar2.offset;
                            yecVar2.language = qk2Var.a;
                            arrayList.add(yecVar2);
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                        }
                    }
                }
            }
            q69[] q69VarArr = (q69[]) spanned.getSpans(0, charSequenceArr[0].length(), q69.class);
            if (q69VarArr != null && q69VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (q69 q69Var : q69VarArr) {
                    if (q69Var != null) {
                        try {
                            iec iecVar = new iec();
                            iecVar.offset = spanned.getSpanStart(q69Var);
                            iecVar.length = Math.min(spanned.getSpanEnd(q69Var), charSequenceArr[0].length()) - iecVar.offset;
                            iecVar.collapsed = q69Var.e;
                            arrayList.add(iecVar);
                        } catch (Exception e4) {
                            qe4.g(e4, true);
                        }
                    }
                }
            }
            tq4[] tq4VarArr = (tq4[]) spanned.getSpans(0, charSequenceArr[0].length(), tq4.class);
            if (tq4VarArr != null && tq4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (tq4 tq4Var : tq4VarArr) {
                    if (tq4Var != null) {
                        try {
                            sec secVar = new sec();
                            secVar.offset = spanned.getSpanStart(tq4Var);
                            secVar.length = Math.min(spanned.getSpanEnd(tq4Var), charSequenceArr[0].length()) - secVar.offset;
                            sec secVar2 = tq4Var.b;
                            secVar.relative = secVar2.relative;
                            secVar.short_time = secVar2.short_time;
                            secVar.long_time = secVar2.long_time;
                            secVar.long_date = secVar2.long_date;
                            secVar.short_date = secVar2.short_date;
                            secVar.day_of_week = secVar2.day_of_week;
                            secVar.date = secVar2.date;
                            arrayList.add(secVar);
                        } catch (Exception e5) {
                            qe4.g(e5, true);
                        }
                    }
                }
            }
            if (spanned instanceof Spannable) {
                Spannable spannable = (Spannable) spanned;
                pm.c(spannable, 1, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, charSequenceArr[0].length(), URLSpan.class);
                if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (int i20 = 0; i20 < uRLSpanArr.length; i20++) {
                        URLSpan uRLSpan = uRLSpanArr[i20];
                        if (!(uRLSpan instanceof gff) && !(uRLSpan instanceof hff) && !(uRLSpan instanceof tq4)) {
                            ffc ffcVar = new ffc();
                            ffcVar.offset = spanned.getSpanStart(uRLSpanArr[i20]);
                            ffcVar.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i20]), charSequenceArr[0].length()) - ffcVar.offset;
                            ffcVar.url = uRLSpanArr[i20].getURL();
                            arrayList.add(ffcVar);
                            spannable.removeSpan(uRLSpanArr[i20]);
                        }
                    }
                }
            }
        }
        CharSequence charSequence6 = charSequenceArr[0];
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (charSequence6 != null && charSequence6.length() >= 48) {
            Matcher matcher = k2.matcher(charSequence6);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                while (true) {
                    if (i < arrayList.size()) {
                        fec fecVar2 = (fec) arrayList.get(i);
                        int i21 = fecVar2.offset;
                        i = (pm.D1(start, end, i21, fecVar2.length + i21) && ((fecVar2 instanceof yec) || (fecVar2 instanceof mec) || (fecVar2 instanceof ffc) || (fecVar2 instanceof cfc) || (fecVar2 instanceof bfc))) ? 0 : i + 1;
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            qe4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            cfc cfcVar = new cfc();
                            cfcVar.offset = start;
                            cfcVar.length = end - start;
                            arrayList.add(cfcVar);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence6 = m1(m1(m1(charSequence6, X1, arrayList, new qf6((byte) 13)), Y1, arrayList, new qf6((byte) 14)), Z1, arrayList, new qf6((byte) 15));
            if (z) {
                charSequence6 = m1(charSequence6, a2, arrayList, new qf6((byte) 16));
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(0) == '\n' || charSequence6.charAt(0) == ' ')) {
            int i22 = 1;
            charSequence6 = charSequence6.subSequence(1, charSequence6.length());
            int i23 = 0;
            while (i23 < arrayList.size()) {
                fec fecVar3 = (fec) arrayList.get(i23);
                int i24 = fecVar3.offset;
                if (i24 == 0) {
                    fecVar3.length -= i22;
                }
                fecVar3.offset = Math.max(0, i24 - 1);
                i23++;
                i22 = 1;
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(charSequence6.length() - 1) == '\n' || charSequence6.charAt(charSequence6.length() - 1) == ' ')) {
            charSequence6 = charSequence6.subSequence(0, charSequence6.length() - 1);
            for (int i25 = 0; i25 < arrayList.size(); i25++) {
                fec fecVar4 = (fec) arrayList.get(i25);
                if (fecVar4.offset + fecVar4.length > charSequence6.length()) {
                    fecVar4.length--;
                }
            }
        }
        charSequenceArr[0] = charSequence6;
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x001e, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x001c, code lost:
    
        if (r7.l0[r11] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r7.o0 != false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [kae, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v3, types: [gce, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [gce, org.telegram.tgnet.TLMethod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z, boolean z2, boolean z3, int i) {
        ?? gceVar;
        qbe qbeVar;
        boolean[] zArr = this.k0;
        boolean z4 = false;
        byte b = 1;
        if (z) {
            if (this.n0) {
                return;
            } else {
                this.n0 = true;
            }
        } else if (zArr[i]) {
            return;
        } else {
            zArr[i] = true;
        }
        if (z2) {
            getMessagesStorage().a.b(new qv6(this, z, i, z4 ? 1 : 0));
            return;
        }
        SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).e4;
        if (!z3) {
            if (Math.abs(System.currentTimeMillis() - (z ? sharedPreferences.getLong("lastGifLoadTime", 0L) : i == 0 ? sharedPreferences.getLong("lastStickersLoadTime", 0L) : i == 1 ? sharedPreferences.getLong("lastStickersLoadTimeMask", 0L) : i == 3 ? sharedPreferences.getLong("lastStickersLoadTimeGreet", 0L) : i == 5 ? sharedPreferences.getLong("lastStickersLoadTimeEmojiPacks", 0L) : i == 7 ? sharedPreferences.getLong("lastStickersLoadTimePremiumStickers", 0L) : sharedPreferences.getLong("lastStickersLoadTimeFavs", 0L))) < 3600000) {
                if (z) {
                    this.n0 = false;
                    return;
                } else {
                    zArr[i] = false;
                    return;
                }
            }
        }
        if (z) {
            vbe vbeVar = new vbe();
            vbeVar.hash = q(ws7.d3, this.m0);
            getConnectionsManager().sendRequest(vbeVar, new cv6(this, i, b));
            return;
        }
        byte b3 = 2;
        ArrayList[] arrayListArr = this.j0;
        if (i == 2) {
            ?? kaeVar = new kae();
            kaeVar.hash = q(ws7.d3, arrayListArr[i]);
            qbeVar = kaeVar;
        } else {
            if (i == 3) {
                gceVar = new gce();
                gceVar.emoticon = "👋".concat(wx3.c("⭐"));
                gceVar.hash = q(ws7.d3, arrayListArr[i]);
            } else if (i == 7) {
                gceVar = new gce();
                gceVar.emoticon = "📂".concat(wx3.c("⭐"));
                gceVar.hash = q(ws7.d3, arrayListArr[i]);
            } else {
                qbe qbeVar2 = new qbe();
                qbeVar2.hash = q(ws7.d3, arrayListArr[i]);
                qbeVar2.attached = i == 1;
                qbeVar = qbeVar2;
            }
            qbeVar = gceVar;
        }
        getConnectionsManager().sendRequest(qbeVar, new cv6(this, i, b3));
    }

    public final void Z1(dpd dpdVar) {
        if (dpdVar == null || dpdVar.set == null) {
            return;
        }
        byte b = 4;
        getMessagesStorage().a.b(new xs6(this, dpdVar, b));
        if (this.N0) {
            return;
        }
        this.N0 = true;
        getMessagesStorage().a.b(new rv6(this, b));
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i >= arrayListArr[0].size()) {
                return j;
            }
            rzc rzcVar = ((szc) arrayListArr[0].get(i)).set;
            if (!rzcVar.archived) {
                j = s(j, rzcVar.id);
            }
            i++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v15 long, still in use, count: 2, list:
          (r13v15 long) from 0x01e5: PHI (r13v16 long) = (r13v15 long), (r13v18 long), (r13v19 long) binds: [B:196:0x01e1, B:162:0x01e3, B:161:0x01d8] A[DONT_GENERATE, DONT_INLINE]
          (r13v15 long) from 0x01df: CMP_L (r13v15 long), (0 long) A[WRAPPED] (LINE:480)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0382 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, uze r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw6.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, uze):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        return (zArr[0] && this.R0 == 0 && zArr[1]) || this.k1 || this.l1;
    }

    public final void b(dpd dpdVar) {
        long j = dpdVar.set.id;
        bm6 bm6Var = this.M;
        if (bm6Var.h(j) < 0) {
            String str = dpdVar.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            rzc rzcVar = dpdVar.set;
            int i = rzcVar.masks ? 1 : rzcVar.emojis ? 5 : 0;
            ArrayList[] arrayListArr = this.K;
            arrayListArr[i].add(0, dpdVar);
            bm6Var.k(dpdVar.set.id, dpdVar);
            this.N.k(dpdVar.set.id, dpdVar);
            concurrentHashMap.put(dpdVar.set.short_name, dpdVar);
            bm6 bm6Var2 = new bm6();
            for (int i3 = 0; i3 < dpdVar.documents.size(); i3++) {
                TLRPC.Document document = dpdVar.documents.get(i3);
                bm6Var2.k(document.id, document);
            }
            for (int i4 = 0; i4 < dpdVar.packs.size(); i4++) {
                qzc qzcVar = dpdVar.packs.get(i4);
                String replace = qzcVar.emoticon.replace("️", "");
                qzcVar.emoticon = replace;
                ArrayList arrayList = (ArrayList) this.h0.get(replace);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.h0.put(qzcVar.emoticon, arrayList);
                }
                for (int i5 = 0; i5 < qzcVar.documents.size(); i5++) {
                    Long l = qzcVar.documents.get(i5);
                    if (this.g0.h(l.longValue()) < 0) {
                        this.g0.k(l.longValue(), qzcVar.emoticon);
                    }
                    TLRPC.Document document2 = (TLRPC.Document) bm6Var2.f(l.longValue());
                    if (document2 != null) {
                        arrayList.add(document2);
                    }
                }
            }
            this.b0[i] = t(arrayListArr[i]);
            getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.TRUE);
            d1(i, false, true);
        }
    }

    public final dpd b0(rzc rzcVar) {
        rzc rzcVar2;
        dpd dpdVar = (dpd) this.M.f(rzcVar.id);
        if (dpdVar == null) {
            dpdVar = (dpd) this.Q.f(rzcVar.id);
            if (dpdVar != null && (rzcVar2 = dpdVar.set) != null) {
                if (rzcVar2.hash != rzcVar.hash) {
                    P0(rzcVar, false);
                }
                return dpdVar;
            }
            P0(rzcVar, true);
        }
        return dpdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1() {
        Throwable th;
        pwb pwbVar;
        SharedPreferences l = vp1.l(new StringBuilder("restrictedstatuses_"), this.currentAccount, a.b, 0);
        pwb pwbVar2 = null;
        String string = l.getString("restrictedstatuses", null);
        long j = l.getLong("restrictedstatuses_last_check", 0L);
        byte b = 1;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                pwbVar = (pwb) owb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    this.S1 = pwbVar;
                } catch (Throwable th2) {
                    th = th2;
                    qe4.g(th, true);
                    pwbVar2 = pwbVar;
                    if (pwbVar2 != null) {
                    }
                    kwd kwdVar = new kwd();
                    if (pwbVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(kwdVar, new zs6(this, l, b));
                }
            } catch (Throwable th3) {
                th = th3;
                pwbVar = null;
            }
            pwbVar2 = pwbVar;
        }
        if (pwbVar2 != null || System.currentTimeMillis() - j > 86400000) {
            kwd kwdVar2 = new kwd();
            if (pwbVar2 != null) {
                kwdVar2.hash = pwbVar2.hash;
            }
            getConnectionsManager().sendRequest(kwdVar2, new zs6(this, l, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(String str, final long j, final long j3, final int i, final int i3, final long j4, boolean z, final s8d s8dVar, final iqb iqbVar, final boolean z2, final p99 p99Var) {
        long j5;
        String str2;
        long j6;
        int i4;
        int i5;
        boolean z3;
        long j7;
        s8d s8dVar2;
        iqb iqbVar2;
        p99 p99Var2;
        SparseArray[] sparseArrayArr;
        int i6;
        boolean z4;
        final String str3;
        final int i7;
        final int i8;
        sod sodVar;
        int j1;
        long j8;
        boolean z5 = !z;
        if (this.P0 != 0) {
            this.j1 = false;
            getConnectionsManager().cancelRequest(this.P0, true);
            this.P0 = 0;
        }
        if (this.Q0 != 0) {
            getConnectionsManager().cancelRequest(this.Q0, true);
            this.Q0 = 0;
        }
        int[] iArr = this.a1;
        SparseArray[] sparseArrayArr2 = this.f1;
        boolean[] zArr = this.b1;
        ArrayList arrayList = this.c1;
        if (str != null) {
            j5 = 0;
            if (!z) {
                zArr[1] = false;
                zArr[0] = false;
                iArr[1] = 0;
                iArr[0] = 0;
                arrayList.clear();
                this.e1.clear();
                sparseArrayArr2[0].clear();
                sparseArrayArr2[1].clear();
                getNotificationCenter().k(ws7.L0, Integer.valueOf(i));
            }
            str2 = str;
            j6 = j;
            i4 = 0;
        } else {
            if (arrayList.isEmpty()) {
                this.j1 = false;
                return;
            }
            j5 = 0;
            int i9 = ws7.J0;
            if (i3 != 1) {
                if (i3 != 2) {
                    this.j1 = false;
                    return;
                }
                int i10 = this.i1 - 1;
                this.i1 = i10;
                if (i10 < 0) {
                    this.i1 = 0;
                    return;
                }
                if (i10 >= arrayList.size()) {
                    this.i1 = arrayList.size() - 1;
                }
                z77 z77Var = (z77) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(z77Var.j1()), Integer.valueOf(f0()), Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            int i11 = this.i1 + 1;
            this.i1 = i11;
            if (i11 < arrayList.size()) {
                z77 z77Var2 = (z77) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(z77Var2.j1()), Integer.valueOf(f0()), Long.valueOf(z77.E0(z77Var2.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            if (zArr[0] && j3 == 0 && zArr[1]) {
                this.i1--;
                this.j1 = false;
                return;
            }
            String str4 = this.h1;
            z77 z77Var3 = (z77) c50.g(1, arrayList);
            if (z77.E0(z77Var3.k) != j || zArr[0]) {
                j1 = z77.E0(z77Var3.k) == j3 ? z77Var3.j1() : 0;
                zArr[1] = false;
                j8 = j3;
            } else {
                j1 = z77Var3.j1();
                j8 = j;
            }
            j6 = j8;
            i4 = j1;
            str2 = str4;
            z5 = false;
        }
        if (str2 != null) {
            i5 = 1;
            if (str2.trim().startsWith("#") || str2.trim().startsWith("$")) {
                z3 = true;
                if (zArr[0] && !zArr[i5] && j3 != j5) {
                    j6 = j3;
                }
                if (j6 == j || !z5) {
                    j7 = j;
                    s8dVar2 = s8dVar;
                    iqbVar2 = iqbVar;
                    p99Var2 = p99Var;
                    sparseArrayArr = sparseArrayArr2;
                } else {
                    if (j3 != j5) {
                        h4c n1 = getMessagesController().n1(j3);
                        final lee leeVar = new lee();
                        leeVar.peer = n1;
                        this.R0 = j3;
                        int i12 = i5;
                        leeVar.limit = i12;
                        leeVar.q = str2;
                        if (s8dVar != null) {
                            leeVar.from_id = gg7.q1(s8dVar);
                            leeVar.flags |= i12;
                        } else if (iqbVar != null) {
                            leeVar.from_id = gg7.o1(iqbVar);
                            leeVar.flags |= i12;
                        }
                        if (j4 != j5) {
                            if (j == getUserConfig().e() || getMessagesController().F2(j6)) {
                                leeVar.saved_peer_id = getMessagesController().n1(j4);
                                leeVar.flags |= 4;
                            } else {
                                leeVar.top_msg_id = (int) j4;
                                leeVar.flags |= 2;
                            }
                        }
                        if (p99Var != null) {
                            leeVar.saved_reaction.add(p99Var.g());
                            leeVar.flags |= 8;
                        }
                        leeVar.filter = new ric((byte) 2);
                        this.Q0 = getConnectionsManager().sendRequest(leeVar, new RequestDelegate() { // from class: fv6
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject, jxb jxbVar) {
                                final cw6 cw6Var = cw6.this;
                                final long j9 = j3;
                                final lee leeVar2 = leeVar;
                                final long j10 = j;
                                final int i13 = i;
                                final byte b = i3;
                                final long j11 = j4;
                                final s8d s8dVar3 = s8dVar;
                                final iqb iqbVar3 = iqbVar;
                                final boolean z6 = z2;
                                final p99 p99Var3 = p99Var;
                                pm.h3(new Runnable() { // from class: sv6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        cw6 cw6Var2 = cw6.this;
                                        int[] iArr2 = cw6Var2.a1;
                                        boolean[] zArr2 = cw6Var2.b1;
                                        long j12 = cw6Var2.R0;
                                        long j13 = j9;
                                        if (j12 == j13) {
                                            cw6Var2.Q0 = 0;
                                            TLObject tLObject2 = tLObject;
                                            lee leeVar3 = leeVar2;
                                            long j14 = j10;
                                            int i14 = i13;
                                            byte b3 = b;
                                            long j15 = j11;
                                            s8d s8dVar4 = s8dVar3;
                                            iqb iqbVar4 = iqbVar3;
                                            boolean z7 = z6;
                                            p99 p99Var4 = p99Var3;
                                            if (tLObject2 == null) {
                                                zArr2[1] = true;
                                                iArr2[1] = 0;
                                                cw6Var2.b2(leeVar3.q, j14, j13, i14, b3, j15, true, s8dVar4, iqbVar4, z7, p99Var4);
                                            } else {
                                                pnd pndVar = (pnd) tLObject2;
                                                zArr2[1] = pndVar.messages.isEmpty();
                                                iArr2[1] = pndVar instanceof tnd ? pndVar.count : pndVar.messages.size();
                                                cw6Var2.b2(leeVar3.q, j14, j13, i14, b3, j15, true, s8dVar4, iqbVar4, z7, p99Var4);
                                            }
                                        }
                                    }
                                });
                            }
                        }, 2);
                        return;
                    }
                    j7 = j;
                    s8dVar2 = s8dVar;
                    iqbVar2 = iqbVar;
                    p99Var2 = p99Var;
                    sparseArrayArr = sparseArrayArr2;
                    this.R0 = j5;
                    zArr[1] = true;
                    iArr[1] = 0;
                }
                final lee leeVar2 = new lee();
                leeVar2.peer = getMessagesController().n1(j6);
                this.W0 = i;
                this.T0 = j7;
                this.X0 = s8dVar2;
                this.Y0 = iqbVar2;
                this.S0 = j4;
                this.U0 = p99Var2;
                leeVar2.limit = 21;
                leeVar2.q = str2 == null ? str2 : "";
                leeVar2.offset_id = i4;
                if (s8dVar2 == null) {
                    leeVar2.from_id = gg7.q1(s8dVar2);
                    leeVar2.flags |= 1;
                } else if (iqbVar2 != null) {
                    leeVar2.from_id = gg7.o1(iqbVar2);
                    leeVar2.flags |= 1;
                }
                this.k1 = false;
                this.l1 = false;
                i6 = this.V0 + 1;
                this.V0 = i6;
                z4 = j7 != getUserConfig().e();
                if (z4 || p99Var2 == null || !z5) {
                    str3 = str2;
                    i7 = i6;
                } else {
                    this.i1 = 0;
                    this.d1.clear();
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    gg7 messagesController = getMessagesController();
                    long j9 = this.S0;
                    bm6 bm6Var = messagesController.Y4;
                    if (bm6Var != null && (sodVar = (sod) bm6Var.f(j9)) != null) {
                        for (int i13 = 0; i13 < sodVar.tags.size(); i13++) {
                            if (p99Var2.f(sodVar.tags.get(i13).reaction)) {
                                i8 = sodVar.tags.get(i13).count;
                                break;
                            }
                        }
                    }
                    i8 = 0;
                    this.Z0 = TextUtils.isEmpty(leeVar2.q) ? i8 : 0;
                    this.k1 = true;
                    this.l1 = false;
                    wi7 messagesStorage = getMessagesStorage();
                    qqc g = p99Var.g();
                    long j10 = this.S0;
                    ArrayList arrayList2 = this.e1;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    i7 = i6;
                    vjf vjfVar = new vjf() { // from class: gv6
                        @Override // vjf
                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            ArrayList arrayList4 = (ArrayList) obj2;
                            ArrayList arrayList5 = (ArrayList) obj3;
                            ArrayList arrayList6 = (ArrayList) obj4;
                            cw6 cw6Var = cw6.this;
                            if (i7 == cw6Var.V0) {
                                cw6Var.l1 = arrayList3.size() == i8;
                                cw6Var.k1 = false;
                                cw6Var.getMessagesController().o4(arrayList4, true);
                                cw6Var.getMessagesController().h4(arrayList5, true);
                                en.g(cw6Var.currentAccount).d(arrayList6);
                                cw6Var.e1 = arrayList3;
                                cw6Var.o2();
                                cw6Var.getNotificationCenter().k(ws7.J0, Integer.valueOf(i), 0, Integer.valueOf(cw6Var.f0()), Long.valueOf(j), Integer.valueOf(cw6Var.i1), Integer.valueOf(cw6Var.l0()), Boolean.TRUE);
                            }
                        }
                    };
                    tq3 tq3Var = messagesStorage.a;
                    String str5 = str2;
                    ji7 ji7Var = new ji7(messagesStorage, str5, j10, g, ws7.W4, size, true, vjfVar);
                    str3 = str5;
                    tq3Var.b(ji7Var);
                }
                if (this.S0 != 0) {
                    if (j6 == getUserConfig().e() || getMessagesController().F2(j6)) {
                        leeVar2.saved_peer_id = getMessagesController().n1(this.S0);
                        leeVar2.flags |= 4;
                    } else {
                        leeVar2.top_msg_id = (int) this.S0;
                        leeVar2.flags |= 2;
                    }
                }
                if (p99Var != null) {
                    leeVar2.saved_reaction.add(p99Var.g());
                    leeVar2.flags |= 8;
                }
                leeVar2.filter = new ric((byte) 2);
                this.h1 = str3;
                final int i14 = i7;
                final s8d s8dVar3 = s8dVar2;
                final boolean z6 = z4;
                final boolean z7 = z3;
                final long j11 = j6;
                this.P0 = getConnectionsManager().sendRequest(leeVar2, new RequestDelegate() { // from class: hv6
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, jxb jxbVar) {
                        final ArrayList arrayList3 = new ArrayList();
                        final cw6 cw6Var = cw6.this;
                        final lee leeVar3 = leeVar2;
                        boolean z8 = z6;
                        if (jxbVar == null) {
                            pnd pndVar = (pnd) tLObject;
                            int min = Math.min(pndVar.messages.size(), leeVar3.limit - 1);
                            int i15 = 0;
                            while (i15 < min) {
                                boolean z9 = z8;
                                z77 z77Var4 = new z77(cw6Var.currentAccount, pndVar.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                                if (z77Var4.L2()) {
                                    z77Var4.W2 = true;
                                }
                                z77Var4.a6(str3, !z7);
                                arrayList3.add(z77Var4);
                                i15++;
                                z8 = z9;
                            }
                        }
                        final boolean z10 = z8;
                        final int i16 = i14;
                        final boolean z11 = z2;
                        final long j12 = j11;
                        final long j13 = j;
                        final int i17 = i;
                        final long j14 = j3;
                        final long j15 = j4;
                        final s8d s8dVar4 = s8dVar3;
                        final iqb iqbVar3 = iqbVar;
                        pm.h3(new Runnable() { // from class: lt6
                            @Override // java.lang.Runnable
                            public final void run() {
                                final cw6 cw6Var2 = cw6.this;
                                if (i16 == cw6Var2.V0) {
                                    cw6Var2.P0 = 0;
                                    final boolean z12 = z11;
                                    if (!z12) {
                                        cw6Var2.j1 = false;
                                    }
                                    TLObject tLObject2 = tLObject;
                                    if (tLObject2 != null) {
                                        final pnd pndVar2 = (pnd) tLObject2;
                                        int i18 = 0;
                                        while (i18 < pndVar2.messages.size()) {
                                            fac facVar = pndVar2.messages.get(i18);
                                            if ((facVar instanceof uhc) || (facVar.action instanceof bcc)) {
                                                pndVar2.messages.remove(i18);
                                                i18--;
                                            }
                                            i18++;
                                        }
                                        cw6Var2.getMessagesStorage().s1(pndVar2.users, pndVar2.chats, true, true);
                                        cw6Var2.getMessagesController().o4(pndVar2.users, false);
                                        cw6Var2.getMessagesController().h4(pndVar2.chats, false);
                                        final lee leeVar4 = leeVar3;
                                        final long j16 = j12;
                                        final long j17 = j13;
                                        final int i19 = i17;
                                        final ArrayList arrayList4 = arrayList3;
                                        final boolean z13 = z10;
                                        final long j18 = j14;
                                        final long j19 = j15;
                                        final s8d s8dVar5 = s8dVar4;
                                        final iqb iqbVar4 = iqbVar3;
                                        Runnable runnable = new Runnable() { // from class: iu6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long j20;
                                                boolean z14;
                                                cw6 cw6Var3 = cw6.this;
                                                boolean[] zArr2 = cw6Var3.b1;
                                                int[] iArr2 = cw6Var3.a1;
                                                ArrayList arrayList5 = cw6Var3.c1;
                                                SparseArray[] sparseArrayArr3 = cw6Var3.f1;
                                                ArrayList arrayList6 = cw6Var3.d1;
                                                lee leeVar5 = leeVar4;
                                                int i20 = leeVar5.offset_id;
                                                long j21 = j16;
                                                long j22 = j17;
                                                int i21 = i19;
                                                boolean z15 = true;
                                                if (i20 == 0 && j21 == j22) {
                                                    cw6Var3.i1 = 0;
                                                    arrayList6.clear();
                                                    sparseArrayArr3[0].clear();
                                                    sparseArrayArr3[1].clear();
                                                    iArr2[0] = 0;
                                                    j20 = j22;
                                                    cw6Var3.getNotificationCenter().k(ws7.L0, Integer.valueOf(i21));
                                                } else {
                                                    j20 = j22;
                                                }
                                                pnd pndVar3 = pndVar2;
                                                int min2 = Math.min(pndVar3.messages.size(), leeVar5.limit - 1);
                                                int i22 = 0;
                                                boolean z16 = false;
                                                while (true) {
                                                    z14 = z15;
                                                    if (i22 >= min2) {
                                                        break;
                                                    }
                                                    z77 z77Var5 = (z77) arrayList4.get(i22);
                                                    arrayList6.add(z77Var5);
                                                    int i23 = min2;
                                                    sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(z77Var5.j1(), z77Var5);
                                                    i22++;
                                                    z15 = z14 ? 1 : 0;
                                                    z16 = z15;
                                                    min2 = i23;
                                                    sparseArrayArr3 = sparseArrayArr3;
                                                }
                                                cw6Var3.o2();
                                                zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = pndVar3.messages.size() < leeVar5.limit ? z14 ? 1 : 0 : false;
                                                iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((pndVar3 instanceof tnd) || (pndVar3 instanceof qnd)) ? pndVar3.count : pndVar3.messages.size();
                                                boolean isEmpty = arrayList6.isEmpty();
                                                int i24 = ws7.J0;
                                                boolean z17 = z12;
                                                if (isEmpty) {
                                                    ws7 notificationCenter = cw6Var3.getNotificationCenter();
                                                    Integer valueOf = Integer.valueOf(i21);
                                                    Integer valueOf2 = Integer.valueOf(cw6Var3.f0());
                                                    Boolean valueOf3 = Boolean.valueOf(z17);
                                                    Object[] objArr = new Object[7];
                                                    objArr[0] = valueOf;
                                                    objArr[z14 ? 1 : 0] = 0;
                                                    objArr[2] = valueOf2;
                                                    objArr[3] = 0L;
                                                    objArr[4] = 0;
                                                    objArr[5] = 0;
                                                    objArr[6] = valueOf3;
                                                    notificationCenter.k(i24, objArr);
                                                } else if (z16) {
                                                    if (cw6Var3.i1 >= arrayList5.size()) {
                                                        cw6Var3.i1 = arrayList5.size() - 1;
                                                    }
                                                    z77 z77Var6 = (z77) arrayList5.get(cw6Var3.i1);
                                                    ws7 notificationCenter2 = cw6Var3.getNotificationCenter();
                                                    Integer valueOf4 = Integer.valueOf(i21);
                                                    Integer valueOf5 = Integer.valueOf(z77Var6.j1());
                                                    Integer valueOf6 = Integer.valueOf(cw6Var3.f0());
                                                    Long valueOf7 = Long.valueOf(z77.E0(z77Var6.k));
                                                    Integer valueOf8 = Integer.valueOf(cw6Var3.i1);
                                                    Integer valueOf9 = Integer.valueOf(cw6Var3.l0());
                                                    Boolean valueOf10 = Boolean.valueOf(z17);
                                                    Object[] objArr2 = new Object[7];
                                                    objArr2[0] = valueOf4;
                                                    objArr2[z14 ? 1 : 0] = valueOf5;
                                                    objArr2[2] = valueOf6;
                                                    objArr2[3] = valueOf7;
                                                    objArr2[4] = valueOf8;
                                                    objArr2[5] = valueOf9;
                                                    objArr2[6] = valueOf10;
                                                    notificationCenter2.k(i24, objArr2);
                                                } else if (z13) {
                                                    ws7 notificationCenter3 = cw6Var3.getNotificationCenter();
                                                    Integer valueOf11 = Integer.valueOf(i21);
                                                    Integer valueOf12 = Integer.valueOf(cw6Var3.f0());
                                                    Long valueOf13 = Long.valueOf(j20);
                                                    Integer valueOf14 = Integer.valueOf(cw6Var3.i1);
                                                    Integer valueOf15 = Integer.valueOf(cw6Var3.l0());
                                                    Object[] objArr3 = new Object[7];
                                                    objArr3[0] = valueOf11;
                                                    objArr3[z14 ? 1 : 0] = 0;
                                                    objArr3[2] = valueOf12;
                                                    objArr3[3] = valueOf13;
                                                    objArr3[4] = valueOf14;
                                                    objArr3[5] = valueOf15;
                                                    objArr3[6] = Boolean.FALSE;
                                                    notificationCenter3.k(i24, objArr3);
                                                }
                                                if (j21 == j20 && zArr2[0]) {
                                                    long j23 = j18;
                                                    if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                        return;
                                                    }
                                                    cw6Var3.b2(cw6Var3.h1, j20, j23, i21, 0, j19, true, s8dVar5, iqbVar4, z17, cw6Var3.U0);
                                                }
                                            }
                                        };
                                        if (z13) {
                                            cw6Var2.a1(arrayList4, j17, 0, cw6Var2.S0, runnable, i19, null);
                                        } else {
                                            runnable.run();
                                        }
                                    }
                                }
                            }
                        });
                    }
                }, 2);
            }
        } else {
            i5 = 1;
        }
        z3 = false;
        if (zArr[0]) {
            j6 = j3;
        }
        if (j6 == j) {
        }
        j7 = j;
        s8dVar2 = s8dVar;
        iqbVar2 = iqbVar;
        p99Var2 = p99Var;
        sparseArrayArr = sparseArrayArr2;
        final lee leeVar22 = new lee();
        leeVar22.peer = getMessagesController().n1(j6);
        this.W0 = i;
        this.T0 = j7;
        this.X0 = s8dVar2;
        this.Y0 = iqbVar2;
        this.S0 = j4;
        this.U0 = p99Var2;
        leeVar22.limit = 21;
        leeVar22.q = str2 == null ? str2 : "";
        leeVar22.offset_id = i4;
        if (s8dVar2 == null) {
        }
        this.k1 = false;
        this.l1 = false;
        i6 = this.V0 + 1;
        this.V0 = i6;
        if (j7 != getUserConfig().e()) {
        }
        if (z4) {
        }
        str3 = str2;
        i7 = i6;
        if (this.S0 != 0) {
        }
        if (p99Var != null) {
        }
        leeVar22.filter = new ric((byte) 2);
        this.h1 = str3;
        final int i142 = i7;
        final s8d s8dVar32 = s8dVar2;
        final boolean z62 = z4;
        final boolean z72 = z3;
        final long j112 = j6;
        this.P0 = getConnectionsManager().sendRequest(leeVar22, new RequestDelegate() { // from class: hv6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, jxb jxbVar) {
                final ArrayList arrayList3 = new ArrayList();
                final cw6 cw6Var = cw6.this;
                final lee leeVar3 = leeVar22;
                boolean z8 = z62;
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    int min = Math.min(pndVar.messages.size(), leeVar3.limit - 1);
                    int i15 = 0;
                    while (i15 < min) {
                        boolean z9 = z8;
                        z77 z77Var4 = new z77(cw6Var.currentAccount, pndVar.messages.get(i15), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                        if (z77Var4.L2()) {
                            z77Var4.W2 = true;
                        }
                        z77Var4.a6(str3, !z72);
                        arrayList3.add(z77Var4);
                        i15++;
                        z8 = z9;
                    }
                }
                final boolean z10 = z8;
                final int i16 = i142;
                final boolean z11 = z2;
                final long j12 = j112;
                final long j13 = j;
                final int i17 = i;
                final long j14 = j3;
                final long j15 = j4;
                final s8d s8dVar4 = s8dVar32;
                final iqb iqbVar3 = iqbVar;
                pm.h3(new Runnable() { // from class: lt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        final cw6 cw6Var2 = cw6.this;
                        if (i16 == cw6Var2.V0) {
                            cw6Var2.P0 = 0;
                            final boolean z12 = z11;
                            if (!z12) {
                                cw6Var2.j1 = false;
                            }
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 != null) {
                                final pnd pndVar2 = (pnd) tLObject2;
                                int i18 = 0;
                                while (i18 < pndVar2.messages.size()) {
                                    fac facVar = pndVar2.messages.get(i18);
                                    if ((facVar instanceof uhc) || (facVar.action instanceof bcc)) {
                                        pndVar2.messages.remove(i18);
                                        i18--;
                                    }
                                    i18++;
                                }
                                cw6Var2.getMessagesStorage().s1(pndVar2.users, pndVar2.chats, true, true);
                                cw6Var2.getMessagesController().o4(pndVar2.users, false);
                                cw6Var2.getMessagesController().h4(pndVar2.chats, false);
                                final lee leeVar4 = leeVar3;
                                final long j16 = j12;
                                final long j17 = j13;
                                final int i19 = i17;
                                final ArrayList arrayList4 = arrayList3;
                                final boolean z13 = z10;
                                final long j18 = j14;
                                final long j19 = j15;
                                final s8d s8dVar5 = s8dVar4;
                                final iqb iqbVar4 = iqbVar3;
                                Runnable runnable = new Runnable() { // from class: iu6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j20;
                                        boolean z14;
                                        cw6 cw6Var3 = cw6.this;
                                        boolean[] zArr2 = cw6Var3.b1;
                                        int[] iArr2 = cw6Var3.a1;
                                        ArrayList arrayList5 = cw6Var3.c1;
                                        SparseArray[] sparseArrayArr3 = cw6Var3.f1;
                                        ArrayList arrayList6 = cw6Var3.d1;
                                        lee leeVar5 = leeVar4;
                                        int i20 = leeVar5.offset_id;
                                        long j21 = j16;
                                        long j22 = j17;
                                        int i21 = i19;
                                        boolean z15 = true;
                                        if (i20 == 0 && j21 == j22) {
                                            cw6Var3.i1 = 0;
                                            arrayList6.clear();
                                            sparseArrayArr3[0].clear();
                                            sparseArrayArr3[1].clear();
                                            iArr2[0] = 0;
                                            j20 = j22;
                                            cw6Var3.getNotificationCenter().k(ws7.L0, Integer.valueOf(i21));
                                        } else {
                                            j20 = j22;
                                        }
                                        pnd pndVar3 = pndVar2;
                                        int min2 = Math.min(pndVar3.messages.size(), leeVar5.limit - 1);
                                        int i22 = 0;
                                        boolean z16 = false;
                                        while (true) {
                                            z14 = z15;
                                            if (i22 >= min2) {
                                                break;
                                            }
                                            z77 z77Var5 = (z77) arrayList4.get(i22);
                                            arrayList6.add(z77Var5);
                                            int i23 = min2;
                                            sparseArrayArr3[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(z77Var5.j1(), z77Var5);
                                            i22++;
                                            z15 = z14 ? 1 : 0;
                                            z16 = z15;
                                            min2 = i23;
                                            sparseArrayArr3 = sparseArrayArr3;
                                        }
                                        cw6Var3.o2();
                                        zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = pndVar3.messages.size() < leeVar5.limit ? z14 ? 1 : 0 : false;
                                        iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((pndVar3 instanceof tnd) || (pndVar3 instanceof qnd)) ? pndVar3.count : pndVar3.messages.size();
                                        boolean isEmpty = arrayList6.isEmpty();
                                        int i24 = ws7.J0;
                                        boolean z17 = z12;
                                        if (isEmpty) {
                                            ws7 notificationCenter = cw6Var3.getNotificationCenter();
                                            Integer valueOf = Integer.valueOf(i21);
                                            Integer valueOf2 = Integer.valueOf(cw6Var3.f0());
                                            Boolean valueOf3 = Boolean.valueOf(z17);
                                            Object[] objArr = new Object[7];
                                            objArr[0] = valueOf;
                                            objArr[z14 ? 1 : 0] = 0;
                                            objArr[2] = valueOf2;
                                            objArr[3] = 0L;
                                            objArr[4] = 0;
                                            objArr[5] = 0;
                                            objArr[6] = valueOf3;
                                            notificationCenter.k(i24, objArr);
                                        } else if (z16) {
                                            if (cw6Var3.i1 >= arrayList5.size()) {
                                                cw6Var3.i1 = arrayList5.size() - 1;
                                            }
                                            z77 z77Var6 = (z77) arrayList5.get(cw6Var3.i1);
                                            ws7 notificationCenter2 = cw6Var3.getNotificationCenter();
                                            Integer valueOf4 = Integer.valueOf(i21);
                                            Integer valueOf5 = Integer.valueOf(z77Var6.j1());
                                            Integer valueOf6 = Integer.valueOf(cw6Var3.f0());
                                            Long valueOf7 = Long.valueOf(z77.E0(z77Var6.k));
                                            Integer valueOf8 = Integer.valueOf(cw6Var3.i1);
                                            Integer valueOf9 = Integer.valueOf(cw6Var3.l0());
                                            Boolean valueOf10 = Boolean.valueOf(z17);
                                            Object[] objArr2 = new Object[7];
                                            objArr2[0] = valueOf4;
                                            objArr2[z14 ? 1 : 0] = valueOf5;
                                            objArr2[2] = valueOf6;
                                            objArr2[3] = valueOf7;
                                            objArr2[4] = valueOf8;
                                            objArr2[5] = valueOf9;
                                            objArr2[6] = valueOf10;
                                            notificationCenter2.k(i24, objArr2);
                                        } else if (z13) {
                                            ws7 notificationCenter3 = cw6Var3.getNotificationCenter();
                                            Integer valueOf11 = Integer.valueOf(i21);
                                            Integer valueOf12 = Integer.valueOf(cw6Var3.f0());
                                            Long valueOf13 = Long.valueOf(j20);
                                            Integer valueOf14 = Integer.valueOf(cw6Var3.i1);
                                            Integer valueOf15 = Integer.valueOf(cw6Var3.l0());
                                            Object[] objArr3 = new Object[7];
                                            objArr3[0] = valueOf11;
                                            objArr3[z14 ? 1 : 0] = 0;
                                            objArr3[2] = valueOf12;
                                            objArr3[3] = valueOf13;
                                            objArr3[4] = valueOf14;
                                            objArr3[5] = valueOf15;
                                            objArr3[6] = Boolean.FALSE;
                                            notificationCenter3.k(i24, objArr3);
                                        }
                                        if (j21 == j20 && zArr2[0]) {
                                            long j23 = j18;
                                            if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                return;
                                            }
                                            cw6Var3.b2(cw6Var3.h1, j20, j23, i21, 0, j19, true, s8dVar5, iqbVar4, z17, cw6Var3.U0);
                                        }
                                    }
                                };
                                if (z13) {
                                    cw6Var2.a1(arrayList4, j17, 0, cw6Var2.S0, runnable, i19, null);
                                } else {
                                    runnable.run();
                                }
                            }
                        }
                    }
                });
            }
        }, 2);
    }

    public final void c(TLRPC.Document document, int i, boolean z) {
        if (document == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int size = this.m0.size();
            ArrayList arrayList = this.m0;
            if (i3 >= size) {
                arrayList.add(0, document);
                break;
            }
            TLRPC.Document document2 = (TLRPC.Document) arrayList.get(i3);
            if (document2.id == document.id) {
                this.m0.remove(i3);
                this.m0.add(0, document2);
                break;
            }
            i3++;
        }
        if ((this.m0.size() > getMessagesController().r4.l1.f() && !zhf.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.m1.f()) {
            getMessagesStorage().a.b(new ct6(this, (TLRPC.Document) of4.o(1, this.m0), (byte) 1));
            if (z) {
                pm.h3(new pt6(document, (byte) 2));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(document);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (this.N1) {
            return;
        }
        if (!this.O1 || z) {
            SharedPreferences l = vp1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
            this.K1.clear();
            this.K1.addAll(X0(l));
            this.N1 = true;
            this.O1 = true;
            t9e t9eVar = new t9e();
            t9eVar.hash = l.getLong("hash", 0L);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(t9eVar, new zs6(this, l, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(boolean z, String str, yjf yjfVar) {
        pee peeVar;
        if (z) {
            nee neeVar = new nee();
            neeVar.q = str;
            peeVar = neeVar;
        } else {
            pee peeVar2 = new pee();
            peeVar2.q = str;
            peeVar = peeVar2;
        }
        getConnectionsManager().sendRequestTyped(peeVar, new mc((byte) 0), new my4(yjfVar, (byte) 2));
    }

    public final void d(int i, Object obj, TLRPC.Document document, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        byte b = 0;
        if (i != 3) {
            if (z77.H4(document) || z77.W2(document, true)) {
                int i5 = 0;
                while (true) {
                    arrayListArr = this.j0;
                    if (i5 < arrayListArr[i].size()) {
                        TLRPC.Document document2 = (TLRPC.Document) arrayListArr[i].get(i5);
                        if (document2.id == document.id) {
                            arrayListArr[i].remove(i5);
                            if (!z) {
                                arrayListArr[i].add(0, document2);
                            }
                        } else {
                            i5++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, document);
                    }
                }
                byte b3 = 6;
                int i6 = ws7.Y4;
                if (i == 2) {
                    if (z) {
                        ws7.e().k(i6, 0, document, 4);
                    } else {
                        ws7.e().k(i6, 0, document, Integer.valueOf(arrayListArr[i].size() > getMessagesController().c3 ? 6 : 5));
                    }
                    b9e b9eVar = new b9e();
                    d1c d1cVar = new d1c(b);
                    b9eVar.id = d1cVar;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    d1cVar.file_reference = bArr;
                    if (bArr == null) {
                        d1cVar.file_reference = new byte[0];
                    }
                    b9eVar.unfave = z;
                    getConnectionsManager().sendRequest(b9eVar, new ub5(this, obj, b9eVar, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        ws7.e().k(i6, 0, document, 3);
                        kee keeVar = new kee();
                        d1c d1cVar2 = new d1c(b);
                        keeVar.id = d1cVar2;
                        d1cVar2.id = document.id;
                        d1cVar2.access_hash = document.access_hash;
                        byte[] bArr2 = document.file_reference;
                        d1cVar2.file_reference = bArr2;
                        if (bArr2 == null) {
                            d1cVar2.file_reference = new byte[0];
                        }
                        keeVar.unsave = true;
                        getConnectionsManager().sendRequest(keeVar, new ub5(this, obj, keeVar, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    getMessagesStorage().a.b(new he4(this, i, z ? document : (TLRPC.Document) of4.o(1, arrayListArr[i]), b3));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(document);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(ws7.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final aw6 d2(boolean z, String str, String str2, yjf yjfVar, boolean z2) {
        aw6 aw6Var = new aw6(str, str2, z);
        bw6 bw6Var = (bw6) this.W1.get(aw6Var);
        if (bw6Var == null || (bw6Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(aw6Var)) {
                hashMap.put(aw6Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new zu((Object) this, (Object) aw6Var, (Object) bw6Var, (Object) yjfVar, (byte) 15), false);
                return aw6Var;
            }
        }
        if (bw6Var != null) {
            yjfVar.a(bw6Var.a);
            return aw6Var;
        }
        yjfVar.a(new ArrayList());
        return aw6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(int i, boolean z, boolean z2, boolean z3, yjf yjfVar) {
        long j;
        vae vaeVar;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new vs1(this, i, z2, yjfVar);
                return;
            } else {
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            }
        }
        byte b = 6;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (yjfVar != null) {
                    yjfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new t85((Object) this, i, (Object) yjfVar, (byte) 8));
            return;
        }
        if (i == 3 || i == 6) {
            char c = i != 6 ? (char) 0 : (char) 1;
            zkd zkdVar = new zkd();
            zkdVar.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                zkdVar.sets.add(((szc) arrayListArr[c].get(i3)).set);
            }
            u1(i, zkdVar, new ap0(yjfVar, b));
            return;
        }
        if (i == 4) {
            fce fceVar = new fce();
            fceVar.stickerset = new s6c();
            getConnectionsManager().sendRequest(fceVar, new ue7((Object) this, i, (Object) yjfVar, (byte) 9));
            return;
        }
        long[] jArr = this.b0;
        if (i == 0) {
            f9e f9eVar = new f9e();
            j = z2 ? 0L : jArr[i];
            f9eVar.hash = j;
            vaeVar = f9eVar;
        } else if (i == 5) {
            eae eaeVar = new eae();
            j = z2 ? 0L : jArr[i];
            eaeVar.hash = j;
            vaeVar = eaeVar;
        } else {
            vae vaeVar2 = new vae();
            j = z2 ? 0L : jArr[i];
            vaeVar2.hash = j;
            vaeVar = vaeVar2;
        }
        getConnectionsManager().sendRequest(vaeVar, new ai((Object) this, i, (Object) yjfVar, j, (byte) 3));
    }

    public final void e2(String str) {
        gg7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
        this.s = str;
    }

    public final int f0() {
        int i = 1;
        if (this.i1 >= this.c1.size() - 1) {
            boolean[] zArr = this.b1;
            if (zArr[0] && zArr[1]) {
                i = 0;
            }
        }
        return this.i1 > 0 ? i | 2 : i;
    }

    public final void f1(String str, boolean z, boolean z2) {
        HashSet hashSet = this.W;
        if (hashSet.contains(str)) {
            return;
        }
        if (!z || this.U.get(str) == null) {
            hashSet.add(str);
            if (z2) {
                getMessagesStorage().a.b(new bv6(this, str, z, (byte) 0));
                return;
            }
            fce fceVar = new fce();
            if (Objects.equals(getUserConfig().f0, str)) {
                fceVar.stickerset = new b7c();
            } else if (z) {
                t6c t6cVar = new t6c();
                t6cVar.emoticon = str;
                fceVar.stickerset = t6cVar;
            } else {
                c7c c7cVar = new c7c();
                c7cVar.short_name = str;
                fceVar.stickerset = c7cVar;
            }
            getConnectionsManager().sendRequest(fceVar, new vj1((Object) this, (Object) str, z, (byte) 6));
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        xv6 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (z || nth.B(j)) {
            getMessagesStorage().a.b(new Runnable() { // from class: mu6
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    SQLiteCursor queryFinalized;
                    int i4;
                    int i5;
                    long j4;
                    cw6 cw6Var;
                    int i6 = i3;
                    long j5 = j3;
                    cw6 cw6Var2 = cw6.this;
                    long j6 = j;
                    byte b = i;
                    try {
                        if (j5 != 0) {
                            SQLiteDatabase sQLiteDatabase = cw6Var2.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = cw6Var2.getMessagesStorage().b;
                            Locale locale2 = Locale.US;
                            queryFinalized = sQLiteDatabase2.queryFinalized("SELECT count, old FROM media_counts_v2 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        }
                        if (queryFinalized.next()) {
                            i4 = queryFinalized.intValue(0);
                            i5 = queryFinalized.intValue(1);
                        } else {
                            i4 = -1;
                            i5 = 0;
                        }
                        queryFinalized.dispose();
                        if (i4 == -1 && nth.B(j6)) {
                            SQLiteCursor queryFinalized2 = cw6Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                            if (queryFinalized2.next()) {
                                i4 = queryFinalized2.intValue(0);
                            }
                            int i7 = i4;
                            queryFinalized2.dispose();
                            if (i7 != -1) {
                                j4 = j5;
                                cw6Var2.M1(b, i7, j6, j4);
                                cw6Var = cw6Var2;
                            } else {
                                j4 = j5;
                                cw6Var = cw6Var2;
                            }
                            i4 = i7;
                        } else {
                            j4 = j5;
                            cw6Var = cw6Var2;
                        }
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        pm.h3(new zt6(cw6Var, j6, true, i4, b, i5, j4, i6));
                    } catch (Exception e3) {
                        e = e3;
                        qe4.g(e, z2);
                    }
                }
            });
            return;
        }
        ace aceVar = new ace();
        if (i == 0) {
            aceVar.filters.add(new wic());
        } else if (i == 1) {
            aceVar.filters.add(new sic());
        } else if (i == 2) {
            aceVar.filters.add(new zic());
        } else if (i == 3) {
            aceVar.filters.add(new ajc());
        } else if (i == 4) {
            aceVar.filters.add(new uic());
        } else if (i == 5) {
            aceVar.filters.add(new tic());
        } else if (i == 8) {
            aceVar.filters.add(new yic());
        }
        if (j3 != 0) {
            if (j == getUserConfig().e()) {
                aceVar.saved_peer_id = getMessagesController().n1(j3);
                aceVar.flags |= 4;
            } else {
                aceVar.top_msg_id = (int) j3;
                aceVar.flags |= 1;
            }
        }
        aceVar.peer = getMessagesController().n1(j);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(aceVar, new RequestDelegate() { // from class: at6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    pm.h3(new zt6(cw6.this, j, false, ((uod) vector.objects.get(0)).count, i, 0, j3, i3));
                }
            }
        }), i3);
    }

    public final void g1(boolean z, boolean z2) {
        ArrayList[] arrayListArr = this.y0;
        if (arrayListArr[z ? 1 : 0].isEmpty()) {
            return;
        }
        arrayListArr[z ? 1 : 0].clear();
        ArrayList[] arrayListArr2 = this.w0;
        long r = r(arrayListArr2[z ? 1 : 0], z);
        long[] jArr = this.t0;
        jArr[z ? 1 : 0] = r;
        getNotificationCenter().k(z ? ws7.C0 : ws7.B0, new Object[0]);
        L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
        if (z2) {
            getConnectionsManager().sendRequest(new dde(), new mf1((byte) 2));
        }
    }

    public final void g2(wf0 wf0Var, String str, String str2, String str3) {
        c7c c7cVar = new c7c();
        c7cVar.short_name = str;
        e0(this.currentAccount).n0(c7cVar, 0, false, false, new av6((Object) str2, (Object) wf0Var, (Object) str3, (byte) 1));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new i50((jh0) this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (arrayListArr[0].contains(Long.valueOf(j))) {
                return;
            }
            arrayListArr[0].add(Long.valueOf(j));
            dde ddeVar = new dde();
            ddeVar.id.add(Long.valueOf(j));
            byte b = 2;
            getConnectionsManager().sendRequest(ddeVar, new mf1(b));
            pm.i3(new cu6(this, j, b), 1000L);
        }
    }

    public final void i1(long j, boolean z) {
        this.P.remove(Long.valueOf(j));
        ArrayList arrayList = this.O;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (z) {
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void i2(long j, long j3, boolean z) {
        xv6 V = V(j, j3);
        if (V == null || V.c == z) {
            return;
        }
        V.c = z;
        a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
    }

    public final Integer j0(boolean z) {
        gkd gkdVar;
        ArrayList<rpc> arrayList;
        double d;
        int i;
        double d3;
        zt8 zt8Var;
        yt8 yt8Var;
        yt8 yt8Var2;
        double d4;
        int i3;
        zt8 zt8Var2;
        yt8 yt8Var3;
        if ((z && (!wj0.h().j() || wj0.h().e == null)) || (gkdVar = this.H) == null) {
            return null;
        }
        ArrayList<rpc> arrayList2 = gkdVar.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            rpc rpcVar = arrayList2.get(i5);
            i5++;
            rpc rpcVar2 = rpcVar;
            if (!z) {
                yt8Var2 = null;
                if (rpcVar2.months == 1) {
                    if (n21.b()) {
                    }
                    d4 = rpcVar2.amount;
                    i3 = rpcVar2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            } else if (rpcVar2.current) {
                yt8Var2 = null;
                if (Objects.equals(rpcVar2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), wj0.h().e)) {
                    if (!n21.b() || (zt8Var2 = wj0.l) == null) {
                        d4 = rpcVar2.amount;
                        i3 = rpcVar2.months;
                    } else {
                        ArrayList arrayList3 = zt8Var2.h;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                yt8Var3 = yt8Var2;
                                break;
                            }
                            Object obj = arrayList3.get(i6);
                            i6++;
                            yt8Var3 = (yt8) obj;
                            String str = ((xt8) yt8Var3.b.a.get(0)).d;
                            int i7 = rpcVar2.months;
                            if (i7 != 12) {
                                Locale locale = Locale.ROOT;
                                if (str.equals("P" + i7 + "M")) {
                                    break;
                                }
                            } else if (str.equals("P1Y")) {
                                break;
                            }
                        }
                        if (yt8Var3 == null) {
                            d4 = rpcVar2.amount;
                            i3 = rpcVar2.months;
                        } else {
                            d4 = ((xt8) yt8Var3.b.a.get(0)).b;
                            i3 = rpcVar2.months;
                        }
                    }
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<rpc> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            rpc rpcVar3 = arrayList4.get(i9);
            i9++;
            rpc rpcVar4 = rpcVar3;
            if (z2 && rpcVar4.months == 12) {
                if (n21.b() || (zt8Var = wj0.l) == null) {
                    arrayList = arrayList4;
                    d = rpcVar4.amount;
                    i = rpcVar4.months;
                } else {
                    ArrayList arrayList5 = zt8Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 >= size4) {
                            arrayList = arrayList4;
                            yt8Var = null;
                            break;
                        }
                        Object obj2 = arrayList5.get(i10);
                        i10++;
                        yt8Var = (yt8) obj2;
                        String str2 = ((xt8) yt8Var.b.a.get(i4)).d;
                        int i11 = rpcVar4.months;
                        arrayList = arrayList4;
                        if (i11 != 12) {
                            Locale locale2 = Locale.ROOT;
                            if (str2.equals("P" + i11 + "M")) {
                                break;
                            }
                            arrayList4 = arrayList;
                            i4 = 0;
                        } else {
                            if (str2.equals("P1Y")) {
                                break;
                            }
                            arrayList4 = arrayList;
                            i4 = 0;
                        }
                    }
                    if (yt8Var == null) {
                        d3 = rpcVar4.amount / rpcVar4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((xt8) yt8Var.b.a.get(0)).b;
                        i = rpcVar4.months;
                    }
                }
                d3 = d / i;
                i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
            } else {
                arrayList = arrayList4;
            }
            arrayList4 = arrayList;
        }
        if (!z2 || i8 <= 0) {
            return null;
        }
        return Integer.valueOf(i8);
    }

    public final void j1(long j, boolean z) {
        this.O.remove(Long.valueOf(j));
        ArrayList arrayList = this.P;
        if (z && !arrayList.contains(Long.valueOf(j))) {
            arrayList.add(Long.valueOf(j));
        }
        if (z) {
            return;
        }
        arrayList.remove(Long.valueOf(j));
    }

    public final void j2(Context context, TLObject tLObject, int i, e eVar, boolean z, boolean z2) {
        k2(context, tLObject, null, i, eVar, null, z, z2, null, true);
    }

    public final ArrayList k0(int i, boolean z) {
        ArrayList[] arrayListArr = this.j0;
        ArrayList arrayList = arrayListArr[i];
        if (i == 7) {
            return new ArrayList(arrayListArr[i]);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(0, Math.min(arrayList.size(), 20)));
        if (z && !arrayList2.isEmpty()) {
            arrayList2.add(0, new TLRPC.TL_documentEmpty());
        }
        return arrayList2;
    }

    public final void k1(long j, boolean z, boolean z2) {
        int i = z ? 5 : z2 ? 1 : 0;
        ArrayList u0 = u0(i);
        if (u0 != null) {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                if (((dpd) u0.get(i3)).set.id == j) {
                    dpd dpdVar = (dpd) u0.get(i3);
                    u0.remove(i3);
                    u0.add(0, dpdVar);
                    getNotificationCenter().k(ws7.z0, Integer.valueOf(i), Boolean.FALSE);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(final Context context, final TLObject tLObject, final TLRPC.Document document, final int i, final e eVar, final FrameLayout frameLayout, final boolean z, boolean z2, final Runnable runnable, boolean z3) {
        rzc rzcVar;
        rzc rzcVar2;
        dpd dpdVar;
        dpd dpdVar2;
        int i3;
        int i4;
        ArrayList[] arrayListArr;
        dpd dpdVar3;
        int i5;
        boolean z4 = tLObject instanceof dpd;
        bm6 bm6Var = this.M;
        if (z4) {
            dpdVar2 = (dpd) tLObject;
            rzcVar = dpdVar2.set;
        } else {
            if (!(tLObject instanceof szc)) {
                zw1.b(tLObject.getClass(), "Invalid type of the given stickerSetObject: ");
                return;
            }
            rzcVar = ((szc) tLObject).set;
            if (i == 2) {
                rzcVar2 = rzcVar;
                dpdVar = null;
                i3 = !rzcVar2.masks ? 1 : rzcVar2.emojis ? 5 : 0;
                rzcVar2.archived = i != 1;
                i4 = 0;
                while (true) {
                    arrayListArr = this.K;
                    if (i4 < arrayListArr[i3].size()) {
                        dpdVar3 = dpdVar;
                        i5 = 0;
                        break;
                    }
                    dpd dpdVar4 = (dpd) arrayListArr[i3].get(i4);
                    dpdVar3 = dpdVar;
                    if (dpdVar4.set.id == rzcVar2.id) {
                        arrayListArr[i3].remove(i4);
                        if (i == 2) {
                            dpdVar4.set.title = rzcVar2.title;
                            arrayListArr[i3].add(0, dpdVar4);
                        } else if (z3) {
                            bm6Var.l(dpdVar4.set.id);
                            this.N.l(dpdVar4.set.id);
                            this.R.remove(dpdVar4.set.short_name);
                        }
                        i5 = i4;
                    } else {
                        i4++;
                        dpdVar = dpdVar3;
                    }
                }
                long t = t(arrayListArr[i3]);
                this.b0[i3] = t;
                int i6 = i3;
                O1(i6, this.c0[i3], t, arrayListArr[i3]);
                final int i7 = i6;
                bm6 bm6Var2 = this.X;
                if (i != 2) {
                    Runnable runnable2 = (Runnable) bm6Var2.f(rzcVar2.id);
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        l2(context, i, eVar, frameLayout, z, tLObject, rzcVar2, document, i7, z2);
                    }
                } else if (!z2 || eVar == null) {
                    l2(context, i, eVar, frameLayout, z, tLObject, rzcVar2, document, i7, false);
                } else {
                    f6b f6bVar = new f6b(context, tLObject, 1, i, document, eVar.getResourceProvider());
                    final boolean[] zArr = new boolean[1];
                    j1(rzcVar2.id, true);
                    a41 a41Var = new a41(null, context, false);
                    final int i8 = i5;
                    final rzc rzcVar3 = rzcVar2;
                    final dpd dpdVar5 = dpdVar3;
                    a41Var.b = new Runnable() { // from class: nt6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cw6 cw6Var = cw6.this;
                            long[] jArr = cw6Var.b0;
                            ArrayList[] arrayListArr2 = cw6Var.K;
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            rzc rzcVar4 = rzcVar3;
                            cw6Var.j1(rzcVar4.id, false);
                            rzcVar4.archived = false;
                            byte b = i7;
                            ArrayList arrayList = arrayListArr2[b];
                            int i9 = i8;
                            dpd dpdVar6 = dpdVar5;
                            arrayList.add(i9, dpdVar6);
                            cw6Var.M.k(rzcVar4.id, dpdVar6);
                            cw6Var.N.k(rzcVar4.id, dpdVar6);
                            String str = rzcVar4.short_name;
                            if (str != null) {
                                cw6Var.R.put(str.toLowerCase(), dpdVar6);
                            }
                            cw6Var.X.l(rzcVar4.id);
                            long t2 = cw6.t(arrayListArr2[b]);
                            jArr[b] = t2;
                            cw6Var.O1(b, cw6Var.c0[b], t2, arrayListArr2[b]);
                            Runnable runnable3 = runnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            cw6Var.getNotificationCenter().k(ws7.z0, Integer.valueOf(b), Boolean.TRUE);
                        }
                    };
                    Runnable runnable3 = new Runnable() { // from class: ot6
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            cw6.this.l2(context, i, eVar, frameLayout, z, tLObject, rzcVar3, document, i7, false);
                        }
                    };
                    i7 = i7;
                    a41Var.c = runnable3;
                    f6bVar.setButton(a41Var);
                    bm6Var2.k(rzcVar3.id, new pt6(a41Var, (byte) 0));
                    if (frameLayout != null) {
                        c41.f(frameLayout, f6bVar, 2750).j();
                    } else {
                        c41.g(eVar, f6bVar, 2750).j();
                    }
                }
                getNotificationCenter().k(ws7.z0, Integer.valueOf(i7), Boolean.TRUE);
            }
            dpdVar2 = (dpd) bm6Var.f(rzcVar.id);
            if (dpdVar2 == null) {
                return;
            }
        }
        dpdVar = dpdVar2;
        rzcVar2 = rzcVar;
        if (!rzcVar2.masks) {
        }
        rzcVar2.archived = i != 1;
        i4 = 0;
        while (true) {
            arrayListArr = this.K;
            if (i4 < arrayListArr[i3].size()) {
            }
            i4++;
            dpdVar = dpdVar3;
        }
        long t2 = t(arrayListArr[i3]);
        this.b0[i3] = t2;
        int i62 = i3;
        O1(i62, this.c0[i3], t2, arrayListArr[i3]);
        final int i72 = i62;
        bm6 bm6Var22 = this.X;
        if (i != 2) {
        }
        getNotificationCenter().k(ws7.z0, Integer.valueOf(i72), Boolean.TRUE);
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = vp1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
                    kzb a = kzb.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (a != null) {
                        this.u1.k(Utilities.B(entry.getKey()).longValue(), a);
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        return this.v1;
    }

    public final int l0() {
        ArrayList arrayList = this.d1;
        boolean isEmpty = arrayList.isEmpty();
        int[] iArr = this.a1;
        return isEmpty ? Math.max(Math.max(iArr[0] + iArr[1], this.Z0), arrayList.size()) : Math.max(iArr[0] + iArr[1], arrayList.size());
    }

    public final void l1(String str, TLRPC.Document document, boolean z) {
        this.d0.remove(str);
        pq9 pq9Var = this.D0;
        ArrayList arrayList = pq9Var.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((oq9) arrayList.get(i)).d && str.equals(((oq9) arrayList.get(i)).b)) {
                        arrayList.remove(i);
                        break;
                    }
                    i++;
                }
            }
        } else {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((oq9) arrayList.get(i3)).d && str.equals(((oq9) arrayList.get(i3)).b)) {
                        ((oq9) arrayList.get(i3)).d = false;
                        ((oq9) arrayList.get(i3)).a = document;
                        break;
                    }
                    i3++;
                }
            }
            if (z2) {
                pq9Var.h();
            }
        }
        if (z2) {
            ws7.f(pq9Var.c).k(ws7.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final rzc rzcVar, final TLRPC.Document document, final int i3, final boolean z2) {
        a7c a7cVar = new a7c();
        a7cVar.access_hash = rzcVar.access_hash;
        long j = rzcVar.id;
        a7cVar.id = j;
        if (i == 0) {
            j1(j, true);
            bge bgeVar = new bge();
            bgeVar.stickerset = a7cVar;
            getConnectionsManager().sendRequest(bgeVar, new RequestDelegate() { // from class: hu6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject2, jxb jxbVar) {
                    pm.h3(new he4(cw6.this, rzcVar, i3, (byte) 8));
                }
            });
            return;
        }
        vce vceVar = new vce();
        vceVar.stickerset = a7cVar;
        vceVar.archived = i == 1;
        i1(rzcVar.id, true);
        getConnectionsManager().sendRequest(vceVar, new RequestDelegate() { // from class: gu6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject2, final jxb jxbVar) {
                final cw6 cw6Var = cw6.this;
                final rzc rzcVar2 = rzcVar;
                final e eVar2 = eVar;
                final boolean z3 = z;
                final byte b = i3;
                final boolean z4 = z2;
                final FrameLayout frameLayout2 = frameLayout;
                final Context context2 = context;
                final TLObject tLObject3 = tLObject;
                final TLRPC.Document document2 = document;
                pm.h3(new Runnable() { // from class: pu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        cw6 cw6Var2 = cw6.this;
                        bm6 bm6Var = cw6Var2.X;
                        rzc rzcVar3 = rzcVar2;
                        bm6Var.l(rzcVar3.id);
                        TLObject tLObject4 = tLObject2;
                        boolean z5 = tLObject4 instanceof fpd;
                        e eVar3 = eVar2;
                        byte b3 = b;
                        if (z5) {
                            cw6Var2.E1(eVar3, z3, b3, (fpd) tLObject4);
                        }
                        cw6Var2.e1(b3, false, false, true, new zu6(cw6Var2, rzcVar3, (byte) 1));
                        if (jxbVar == null && z4) {
                            FrameLayout frameLayout3 = frameLayout2;
                            Context context3 = context2;
                            TLObject tLObject5 = tLObject3;
                            TLRPC.Document document3 = document2;
                            if (frameLayout3 != null) {
                                c41.f(frameLayout3, new f6b(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            } else if (eVar3 != null) {
                                c41.g(eVar3, new f6b(context3, tLObject5, 1, 2, document3, eVar3.getResourceProvider()), 1500).j();
                            }
                        }
                    }
                });
            }
        });
    }

    public final boolean m(long j) {
        for (int i = 0; i < this.b.bots.size(); i++) {
            if (this.b.bots.get(i).bot_id == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f A[Catch: Exception -> 0x0137, TryCatch #0 {Exception -> 0x0137, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0013, B:9:0x0033, B:10:0x003f, B:12:0x0045, B:15:0x0064, B:20:0x006a, B:22:0x006e, B:23:0x0082, B:25:0x008b, B:29:0x009d, B:31:0x00a4, B:33:0x00b9, B:38:0x00f6, B:40:0x010f, B:41:0x0118, B:43:0x0114, B:46:0x00fb, B:47:0x0104, B:49:0x0108, B:52:0x00c8, B:54:0x00ce, B:55:0x00de, B:57:0x00e4), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114 A[Catch: Exception -> 0x0137, TryCatch #0 {Exception -> 0x0137, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0013, B:9:0x0033, B:10:0x003f, B:12:0x0045, B:15:0x0064, B:20:0x006a, B:22:0x006e, B:23:0x0082, B:25:0x008b, B:29:0x009d, B:31:0x00a4, B:33:0x00b9, B:38:0x00f6, B:40:0x010f, B:41:0x0118, B:43:0x0114, B:46:0x00fb, B:47:0x0104, B:49:0x0108, B:52:0x00c8, B:54:0x00ce, B:55:0x00de, B:57:0x00e4), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(int i, long j) {
        iqb O0;
        s8d b22;
        String m;
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26) {
                ArrayList arrayList = new ArrayList();
                if (i == 0) {
                    arrayList.add("sdid_" + j);
                    String str = "ndid_" + j;
                    arrayList.add(str);
                    if (i3 >= 30) {
                        for (wma wmaVar : bna.l(a.b, 10)) {
                            if (wmaVar.b.startsWith(str + "_")) {
                                arrayList.add(wmaVar.b);
                            }
                        }
                    }
                }
                if (i == i2) {
                    arrayList.add("bdid_" + j);
                }
                bna.p(a.b, arrayList);
                if (Build.VERSION.SDK_INT >= 30) {
                    qba.d(a.b.getSystemService(qba.l())).removeLongLivedShortcuts(arrayList);
                    return;
                }
                return;
            }
            s8d s8dVar = null;
            if (nth.B(j)) {
                TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
                if (c1 == null) {
                    return;
                } else {
                    b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
                }
            } else {
                if (!nth.D(j)) {
                    if (nth.y(j)) {
                        O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (s8dVar == null) {
                            m = i == 0 ? uv2.m(0, s8dVar.first_name, s8dVar.last_name) : i == i2 ? s8dVar.first_name : "";
                        } else if (O0 == null) {
                            return;
                        } else {
                            m = O0.title;
                        }
                        Intent L = i != 0 ? L(j) : K(j);
                        Intent intent = new Intent();
                        intent.putExtra("android.intent.extra.shortcut.INTENT", L);
                        intent.putExtra("android.intent.extra.shortcut.NAME", m);
                        intent.putExtra("duplicate", false);
                        intent.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
                        a.b.sendBroadcast(intent);
                    }
                    return;
                }
                b22 = getMessagesController().b2(Long.valueOf(j));
            }
            s8dVar = b22;
            O0 = null;
            if (s8dVar == null) {
            }
            if (i != 0) {
            }
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.shortcut.INTENT", L);
            intent2.putExtra("android.intent.extra.shortcut.NAME", m);
            intent2.putExtra("duplicate", false);
            intent2.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
            a.b.sendBroadcast(intent2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        bm6 bm6Var = new bm6();
        for (int i = 0; i < arrayList2.size(); i++) {
            s8d s8dVar = (s8d) arrayList2.get(i);
            bm6Var.k(s8dVar.id, s8dVar);
        }
        bm6 bm6Var2 = new bm6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            iqb iqbVar = (iqb) arrayList3.get(i3);
            bm6Var2.k(iqbVar.id, iqbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        if (!z2) {
            pm.h3(new eu6((Object) this, (Serializable) arrayList2, z, (Object) arrayList3, (Object) arrayList, (Serializable) arrayList4, (Object) bm6Var, (Object) bm6Var2, (byte) 0));
            return null;
        }
        pm.h3(new gi((Object) this, (Object) arrayList2, z, (Object) arrayList3, (byte) 24));
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            fac facVar = (fac) arrayList.get(i5);
            if ((z77.s1(facVar) instanceof rfc) || (z77.s1(facVar) instanceof fgc)) {
                i4++;
            }
            bm6 bm6Var3 = bm6Var2;
            int i6 = i4;
            arrayList4.add(new z77(this.currentAccount, facVar, bm6Var, bm6Var3, false, i6 < 30));
            i5++;
            bm6Var2 = bm6Var3;
            i4 = i6;
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dpd n0(final q6c q6cVar, final Integer num, final boolean z, boolean z2, final yjf yjfVar) {
        dpd dpdVar;
        String str;
        if (q6cVar != null) {
            boolean z3 = q6cVar instanceof a7c;
            if (z3) {
                long j = q6cVar.id;
                bm6 bm6Var = this.M;
                if (bm6Var.d(j)) {
                    dpdVar = (dpd) bm6Var.f(q6cVar.id);
                    if (dpdVar != null) {
                        if (!z2 && yjfVar != null) {
                            yjfVar.a(dpdVar);
                        }
                        return dpdVar;
                    }
                    final String z0 = z0(q6cVar);
                    HashSet hashSet = this.M0;
                    if (yjfVar != null || !hashSet.contains(z0)) {
                        hashSet.add(z0);
                        if (z3) {
                            final byte b = 0;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: su6
                                public final /* synthetic */ cw6 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
                                
                                    if (r5 != null) goto L29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:95:0x0110, code lost:
                                
                                    if (r5 != null) goto L75;
                                 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    dpd dpdVar2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final dpd dpdVar3;
                                    int intValue;
                                    dpd dpdVar4;
                                    final dpd dpdVar5;
                                    int intValue2;
                                    byte b3 = b;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b3) {
                                        case 0:
                                            final cw6 cw6Var = this.b;
                                            final q6c q6cVar2 = q6cVar;
                                            try {
                                                sQLiteCursor = cw6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(q6cVar2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    dpdVar2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                dpdVar2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                dpdVar2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        dpdVar2 = dpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        dpdVar2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            qe4.g(th, true);
                                                            if (nativeByteBuffer != null) {
                                                                nativeByteBuffer.reuse();
                                                                break;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue) {
                                                            byteBufferValue.reuse();
                                                            sQLiteCursor.dispose();
                                                            dpdVar3 = null;
                                                            final byte b4 = 0;
                                                            final String str2 = z0;
                                                            final yjf yjfVar2 = yjfVar;
                                                            final boolean z4 = z;
                                                            pm.h3(new Runnable() { // from class: lv6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b5 = b4;
                                                                    q6c q6cVar3 = q6cVar2;
                                                                    boolean z5 = z4;
                                                                    final yjf yjfVar3 = yjfVar2;
                                                                    final String str3 = str2;
                                                                    dpd dpdVar6 = dpdVar3;
                                                                    final cw6 cw6Var2 = cw6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            HashSet hashSet2 = cw6Var2.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z5) {
                                                                                    cw6Var2.Q(q6cVar3, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar;
                                                                                            rzc rzcVar2;
                                                                                            byte b8 = b6;
                                                                                            yjf yjfVar4 = yjfVar3;
                                                                                            String str4 = str3;
                                                                                            cw6 cw6Var3 = cw6Var2;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str3);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str3);
                                                                                if (yjfVar3 != null) {
                                                                                    yjfVar3.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar = dpdVar6.set;
                                                                                if (rzcVar != null) {
                                                                                    cw6Var2.M.k(rzcVar.id, dpdVar6);
                                                                                    cw6Var2.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var2.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = cw6Var2.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z5) {
                                                                                    cw6Var2.Q(q6cVar3, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b7;
                                                                                            yjf yjfVar4 = yjfVar3;
                                                                                            String str4 = str3;
                                                                                            cw6 cw6Var3 = cw6Var2;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str3);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str3);
                                                                                if (yjfVar3 != null) {
                                                                                    yjfVar3.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar2 = dpdVar6.set;
                                                                                if (rzcVar2 != null) {
                                                                                    cw6Var2.M.k(rzcVar2.id, dpdVar6);
                                                                                    cw6Var2.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var2.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dpdVar2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            dpdVar3 = dpdVar2;
                                            final byte b42 = 0;
                                            final String str22 = z0;
                                            final yjf yjfVar22 = yjfVar;
                                            final boolean z42 = z;
                                            pm.h3(new Runnable() { // from class: lv6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5 = b42;
                                                    q6c q6cVar3 = q6cVar2;
                                                    boolean z5 = z42;
                                                    final yjf yjfVar3 = yjfVar22;
                                                    final String str3 = str22;
                                                    dpd dpdVar6 = dpdVar3;
                                                    final cw6 cw6Var2 = cw6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5) {
                                                        case 0:
                                                            HashSet hashSet2 = cw6Var2.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z5) {
                                                                    cw6Var2.Q(q6cVar3, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b6;
                                                                            yjf yjfVar4 = yjfVar3;
                                                                            String str4 = str3;
                                                                            cw6 cw6Var3 = cw6Var2;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str3);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str3);
                                                                if (yjfVar3 != null) {
                                                                    yjfVar3.a(dpdVar6);
                                                                }
                                                                rzc rzcVar = dpdVar6.set;
                                                                if (rzcVar != null) {
                                                                    cw6Var2.M.k(rzcVar.id, dpdVar6);
                                                                    cw6Var2.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var2.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = cw6Var2.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z5) {
                                                                    cw6Var2.Q(q6cVar3, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b7;
                                                                            yjf yjfVar4 = yjfVar3;
                                                                            String str4 = str3;
                                                                            cw6 cw6Var3 = cw6Var2;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str3);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str3);
                                                                if (yjfVar3 != null) {
                                                                    yjfVar3.a(dpdVar6);
                                                                }
                                                                rzc rzcVar2 = dpdVar6.set;
                                                                if (rzcVar2 != null) {
                                                                    cw6Var2.M.k(rzcVar2.id, dpdVar6);
                                                                    cw6Var2.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var2.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final cw6 cw6Var2 = this.b;
                                            final q6c q6cVar3 = q6cVar;
                                            try {
                                                sQLiteCursor2 = cw6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", q6cVar3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    dpdVar4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                dpdVar4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                dpdVar4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        dpdVar4 = dpd.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                qe4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        dpdVar4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            dpdVar5 = null;
                                                            final byte b5 = 1;
                                                            final String str3 = z0;
                                                            final yjf yjfVar3 = yjfVar;
                                                            final boolean z5 = z;
                                                            pm.h3(new Runnable() { // from class: lv6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    q6c q6cVar32 = q6cVar3;
                                                                    boolean z52 = z5;
                                                                    final yjf yjfVar32 = yjfVar3;
                                                                    final String str32 = str3;
                                                                    dpd dpdVar6 = dpdVar5;
                                                                    final cw6 cw6Var22 = cw6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            HashSet hashSet2 = cw6Var22.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z52) {
                                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b6;
                                                                                            yjf yjfVar4 = yjfVar32;
                                                                                            String str4 = str32;
                                                                                            cw6 cw6Var3 = cw6Var22;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str32);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str32);
                                                                                if (yjfVar32 != null) {
                                                                                    yjfVar32.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar = dpdVar6.set;
                                                                                if (rzcVar != null) {
                                                                                    cw6Var22.M.k(rzcVar.id, dpdVar6);
                                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = cw6Var22.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z52) {
                                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b7;
                                                                                            yjf yjfVar4 = yjfVar32;
                                                                                            String str4 = str32;
                                                                                            cw6 cw6Var3 = cw6Var22;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str32);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str32);
                                                                                if (yjfVar32 != null) {
                                                                                    yjfVar32.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar2 = dpdVar6.set;
                                                                                if (rzcVar2 != null) {
                                                                                    cw6Var22.M.k(rzcVar2.id, dpdVar6);
                                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dpdVar4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            dpdVar5 = dpdVar4;
                                            final byte b52 = 1;
                                            final String str32 = z0;
                                            final yjf yjfVar32 = yjfVar;
                                            final boolean z52 = z;
                                            pm.h3(new Runnable() { // from class: lv6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b52;
                                                    q6c q6cVar32 = q6cVar3;
                                                    boolean z522 = z52;
                                                    final yjf yjfVar322 = yjfVar32;
                                                    final String str322 = str32;
                                                    dpd dpdVar6 = dpdVar5;
                                                    final cw6 cw6Var22 = cw6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = cw6Var22.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z522) {
                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b6;
                                                                            yjf yjfVar4 = yjfVar322;
                                                                            String str4 = str322;
                                                                            cw6 cw6Var3 = cw6Var22;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str322);
                                                                if (yjfVar322 != null) {
                                                                    yjfVar322.a(dpdVar6);
                                                                }
                                                                rzc rzcVar = dpdVar6.set;
                                                                if (rzcVar != null) {
                                                                    cw6Var22.M.k(rzcVar.id, dpdVar6);
                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = cw6Var22.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z522) {
                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b7;
                                                                            yjf yjfVar4 = yjfVar322;
                                                                            String str4 = str322;
                                                                            cw6 cw6Var3 = cw6Var22;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str322);
                                                                if (yjfVar322 != null) {
                                                                    yjfVar322.a(dpdVar6);
                                                                }
                                                                rzc rzcVar2 = dpdVar6.set;
                                                                if (rzcVar2 != null) {
                                                                    cw6Var22.M.k(rzcVar2.id, dpdVar6);
                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                    }
                                }
                            });
                            return null;
                        }
                        if (q6cVar instanceof c7c) {
                            final byte b3 = 1;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: su6
                                public final /* synthetic */ cw6 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
                                
                                    if (r5 != null) goto L29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:95:0x0110, code lost:
                                
                                    if (r5 != null) goto L75;
                                 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    dpd dpdVar2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final dpd dpdVar3;
                                    int intValue;
                                    dpd dpdVar4;
                                    final dpd dpdVar5;
                                    int intValue2;
                                    byte b32 = b3;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b32) {
                                        case 0:
                                            final cw6 cw6Var = this.b;
                                            final q6c q6cVar2 = q6cVar;
                                            try {
                                                sQLiteCursor = cw6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(q6cVar2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    dpdVar2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                dpdVar2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                dpdVar2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        dpdVar2 = dpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        dpdVar2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            qe4.g(th, true);
                                                            if (nativeByteBuffer != null) {
                                                                nativeByteBuffer.reuse();
                                                                break;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue) {
                                                            byteBufferValue.reuse();
                                                            sQLiteCursor.dispose();
                                                            dpdVar3 = null;
                                                            final byte b42 = 0;
                                                            final String str22 = z0;
                                                            final yjf yjfVar22 = yjfVar;
                                                            final boolean z42 = z;
                                                            pm.h3(new Runnable() { // from class: lv6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b42;
                                                                    q6c q6cVar32 = q6cVar2;
                                                                    boolean z522 = z42;
                                                                    final yjf yjfVar322 = yjfVar22;
                                                                    final String str322 = str22;
                                                                    dpd dpdVar6 = dpdVar3;
                                                                    final cw6 cw6Var22 = cw6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = cw6Var22.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b6;
                                                                                            yjf yjfVar4 = yjfVar322;
                                                                                            String str4 = str322;
                                                                                            cw6 cw6Var3 = cw6Var22;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str322);
                                                                                if (yjfVar322 != null) {
                                                                                    yjfVar322.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar = dpdVar6.set;
                                                                                if (rzcVar != null) {
                                                                                    cw6Var22.M.k(rzcVar.id, dpdVar6);
                                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = cw6Var22.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b7;
                                                                                            yjf yjfVar4 = yjfVar322;
                                                                                            String str4 = str322;
                                                                                            cw6 cw6Var3 = cw6Var22;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str322);
                                                                                if (yjfVar322 != null) {
                                                                                    yjfVar322.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar2 = dpdVar6.set;
                                                                                if (rzcVar2 != null) {
                                                                                    cw6Var22.M.k(rzcVar2.id, dpdVar6);
                                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dpdVar2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            dpdVar3 = dpdVar2;
                                            final byte b422 = 0;
                                            final String str222 = z0;
                                            final yjf yjfVar222 = yjfVar;
                                            final boolean z422 = z;
                                            pm.h3(new Runnable() { // from class: lv6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b422;
                                                    q6c q6cVar32 = q6cVar2;
                                                    boolean z522 = z422;
                                                    final yjf yjfVar322 = yjfVar222;
                                                    final String str322 = str222;
                                                    dpd dpdVar6 = dpdVar3;
                                                    final cw6 cw6Var22 = cw6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = cw6Var22.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z522) {
                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b6;
                                                                            yjf yjfVar4 = yjfVar322;
                                                                            String str4 = str322;
                                                                            cw6 cw6Var3 = cw6Var22;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str322);
                                                                if (yjfVar322 != null) {
                                                                    yjfVar322.a(dpdVar6);
                                                                }
                                                                rzc rzcVar = dpdVar6.set;
                                                                if (rzcVar != null) {
                                                                    cw6Var22.M.k(rzcVar.id, dpdVar6);
                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = cw6Var22.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z522) {
                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b7;
                                                                            yjf yjfVar4 = yjfVar322;
                                                                            String str4 = str322;
                                                                            cw6 cw6Var3 = cw6Var22;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str322);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str322);
                                                                if (yjfVar322 != null) {
                                                                    yjfVar322.a(dpdVar6);
                                                                }
                                                                rzc rzcVar2 = dpdVar6.set;
                                                                if (rzcVar2 != null) {
                                                                    cw6Var22.M.k(rzcVar2.id, dpdVar6);
                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final cw6 cw6Var2 = this.b;
                                            final q6c q6cVar3 = q6cVar;
                                            try {
                                                sQLiteCursor2 = cw6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", q6cVar3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    dpdVar4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                dpdVar4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                dpdVar4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        dpdVar4 = dpd.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                qe4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        dpdVar4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            dpdVar5 = null;
                                                            final byte b52 = 1;
                                                            final String str32 = z0;
                                                            final yjf yjfVar32 = yjfVar;
                                                            final boolean z52 = z;
                                                            pm.h3(new Runnable() { // from class: lv6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b52;
                                                                    q6c q6cVar32 = q6cVar3;
                                                                    boolean z522 = z52;
                                                                    final yjf yjfVar322 = yjfVar32;
                                                                    final String str322 = str32;
                                                                    dpd dpdVar6 = dpdVar5;
                                                                    final cw6 cw6Var22 = cw6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = cw6Var22.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b6;
                                                                                            yjf yjfVar4 = yjfVar322;
                                                                                            String str4 = str322;
                                                                                            cw6 cw6Var3 = cw6Var22;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet2.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet2.remove(str322);
                                                                                if (yjfVar322 != null) {
                                                                                    yjfVar322.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar = dpdVar6.set;
                                                                                if (rzcVar != null) {
                                                                                    cw6Var22.M.k(rzcVar.id, dpdVar6);
                                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = cw6Var22.M0;
                                                                            if (dpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                                        @Override // rjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            rzc rzcVar2;
                                                                                            rzc rzcVar22;
                                                                                            byte b8 = b7;
                                                                                            yjf yjfVar4 = yjfVar322;
                                                                                            String str4 = str322;
                                                                                            cw6 cw6Var3 = cw6Var22;
                                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    cw6Var3.M0.remove(str4);
                                                                                                    if (yjfVar4 != null) {
                                                                                                        yjfVar4.a(dpdVar7);
                                                                                                    }
                                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                    break;
                                                                                } else {
                                                                                    hashSet3.remove(str322);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                hashSet3.remove(str322);
                                                                                if (yjfVar322 != null) {
                                                                                    yjfVar322.a(dpdVar6);
                                                                                }
                                                                                rzc rzcVar2 = dpdVar6.set;
                                                                                if (rzcVar2 != null) {
                                                                                    cw6Var22.M.k(rzcVar2.id, dpdVar6);
                                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                                }
                                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dpdVar4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            dpdVar5 = dpdVar4;
                                            final byte b522 = 1;
                                            final String str322 = z0;
                                            final yjf yjfVar322 = yjfVar;
                                            final boolean z522 = z;
                                            pm.h3(new Runnable() { // from class: lv6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5222 = b522;
                                                    q6c q6cVar32 = q6cVar3;
                                                    boolean z5222 = z522;
                                                    final yjf yjfVar3222 = yjfVar322;
                                                    final String str3222 = str322;
                                                    dpd dpdVar6 = dpdVar5;
                                                    final cw6 cw6Var22 = cw6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5222) {
                                                        case 0:
                                                            HashSet hashSet2 = cw6Var22.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z5222) {
                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b6;
                                                                            yjf yjfVar4 = yjfVar3222;
                                                                            String str4 = str3222;
                                                                            cw6 cw6Var3 = cw6Var22;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet2.remove(str3222);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet2.remove(str3222);
                                                                if (yjfVar3222 != null) {
                                                                    yjfVar3222.a(dpdVar6);
                                                                }
                                                                rzc rzcVar = dpdVar6.set;
                                                                if (rzcVar != null) {
                                                                    cw6Var22.M.k(rzcVar.id, dpdVar6);
                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = cw6Var22.M0;
                                                            if (dpdVar6 == null) {
                                                                if (!z5222) {
                                                                    cw6Var22.Q(q6cVar32, new rjf() { // from class: ht6
                                                                        @Override // rjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            rzc rzcVar2;
                                                                            rzc rzcVar22;
                                                                            byte b8 = b7;
                                                                            yjf yjfVar4 = yjfVar3222;
                                                                            String str4 = str3222;
                                                                            cw6 cw6Var3 = cw6Var22;
                                                                            dpd dpdVar7 = (dpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar2 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar2.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    cw6Var3.M0.remove(str4);
                                                                                    if (yjfVar4 != null) {
                                                                                        yjfVar4.a(dpdVar7);
                                                                                    }
                                                                                    if (dpdVar7 != null && (rzcVar22 = dpdVar7.set) != null) {
                                                                                        cw6Var3.M.k(rzcVar22.id, dpdVar7);
                                                                                        cw6Var3.R.put(dpdVar7.set.short_name.toLowerCase(), dpdVar7);
                                                                                        cw6Var3.Z1(dpdVar7);
                                                                                        cw6Var3.getNotificationCenter().k(67, Long.valueOf(dpdVar7.set.id), dpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    break;
                                                                } else {
                                                                    hashSet3.remove(str3222);
                                                                    break;
                                                                }
                                                            } else {
                                                                hashSet3.remove(str3222);
                                                                if (yjfVar3222 != null) {
                                                                    yjfVar3222.a(dpdVar6);
                                                                }
                                                                rzc rzcVar2 = dpdVar6.set;
                                                                if (rzcVar2 != null) {
                                                                    cw6Var22.M.k(rzcVar2.id, dpdVar6);
                                                                    cw6Var22.R.put(dpdVar6.set.short_name.toLowerCase(), dpdVar6);
                                                                }
                                                                cw6Var22.getNotificationCenter().k(67, Long.valueOf(dpdVar6.set.id), dpdVar6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                    }
                                }
                            });
                            return null;
                        }
                        if (z) {
                            hashSet.remove(z0);
                            return null;
                        }
                        Q(q6cVar, new tv0((Object) this, z0, (Object) yjfVar, (Object) q6cVar, (byte) 12));
                        return null;
                    }
                }
            }
            if ((q6cVar instanceof c7c) && (str = q6cVar.short_name) != null) {
                String lowerCase = str.toLowerCase();
                ConcurrentHashMap concurrentHashMap = this.R;
                if (concurrentHashMap.containsKey(lowerCase)) {
                    dpdVar = (dpd) concurrentHashMap.get(q6cVar.short_name.toLowerCase());
                    if (dpdVar != null) {
                    }
                }
            }
            if ((!(q6cVar instanceof w6c) || (dpdVar = this.S) == null) && (!(q6cVar instanceof v6c) || (dpdVar = this.T) == null)) {
                dpdVar = null;
            }
            if (dpdVar != null) {
            }
        }
        return null;
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList == null || this.y || !a3i.e(8200) || this.currentAccount != zhf.w0) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int min = Math.min(arrayList2.size(), 10);
        for (int i = 0; i < min; i++) {
            blb blbVar = (blb) arrayList2.get(i);
            o1(tq5.c(blbVar.activate_animation), 0);
            o1(tq5.c(blbVar.appear_animation), 0);
        }
        for (int i3 = 0; i3 < min; i3++) {
            o1(tq5.c(((blb) arrayList2.get(i3)).effect_animation), 0);
        }
    }

    public final void n2(long j, e2d e2dVar) {
        qlb qlbVar = (qlb) this.B1.get(e2dVar.bot_id + "_" + j);
        if (qlbVar != null) {
            qlbVar.commands = e2dVar.commands;
            getNotificationCenter().k(ws7.F0, qlbVar, 0);
        }
        getMessagesStorage().a.b(new ag6((Object) this, (Object) e2dVar, j, (byte) 3));
    }

    public final void o(ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        bm6 bm6Var2 = new bm6();
        for (int i = 0; i < arrayList2.size(); i++) {
            s8d s8dVar = (s8d) arrayList2.get(i);
            bm6Var2.k(s8dVar.id, s8dVar);
        }
        bm6 bm6Var3 = new bm6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            iqb iqbVar = (iqb) arrayList3.get(i3);
            bm6Var3.k(iqbVar.id, iqbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new z77(this.currentAccount, (fac) arrayList.get(i4), bm6Var2, bm6Var3, false, false));
        }
        pm.h3(new zt0(this, arrayList2, z, arrayList3, arrayList4, bm6Var, j));
    }

    public final dpd o0(q6c q6cVar, boolean z) {
        return n0(q6cVar, null, z, false, null);
    }

    public final void o1(tq5 tq5Var, int i) {
        getFileLoader().Y(tq5Var, null, null, i, 11);
    }

    public final void o2() {
        z77 z77Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            z77 z77Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            z77 z77Var3 = (z77) arrayList3.get(i);
            if ((!z77Var3.L2() || z77Var3.W2) && !hashSet.contains(Integer.valueOf(z77Var3.j1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (((z77) arrayList2.get(i3)).j1() == z77Var3.j1()) {
                        z77Var2 = (z77) arrayList2.get(i3);
                        break;
                    }
                    i3++;
                }
                if (z77Var2 != null) {
                    z77Var3.O(z77Var2);
                    z77Var3.z0 = z77Var2.z0;
                    z77Var3.y0 = z77Var2.y0;
                }
                z77Var3.p2 = true;
                arrayList.add(z77Var3);
                hashSet.add(Integer.valueOf(z77Var3.j1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            z77 z77Var4 = (z77) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(z77Var4.j1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList2.size()) {
                        z77Var = null;
                        break;
                    } else {
                        if (((z77) arrayList2.get(i5)).j1() == z77Var4.j1()) {
                            z77Var = (z77) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    }
                }
                if (z77Var != null) {
                    z77Var4.O(z77Var);
                    z77Var4.z0 = z77Var.z0;
                    z77Var4.y0 = z77Var.y0;
                }
                z77Var4.p2 = true;
                arrayList.add(z77Var4);
                hashSet.add(Integer.valueOf(z77Var4.j1()));
            }
        }
    }

    public final void p() {
        int h = bna.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        if (oia.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((v1d) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        Utilities.e.b(new pv6((Object) this, Build.VERSION.SDK_INT >= 30, (Object) arrayList, (byte) 1));
    }

    public final dpd p0(String str) {
        return (dpd) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new qq9(str, this.currentAccount));
        pq9 pq9Var = this.D0;
        pq9Var.getClass();
        oq9 oq9Var = new oq9();
        oq9Var.b = str;
        int i = pq9Var.d;
        pq9Var.d = i + 1;
        oq9Var.c = i;
        oq9Var.d = true;
        pq9Var.e.add(oq9Var);
    }

    public final dpd q0(long j) {
        return (dpd) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (TLRPC.Document) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(tq5.c(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(fac facVar) {
        r2(facVar, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                rzc rzcVar = ((szc) arrayList.get(i)).set;
                if (!rzcVar.archived) {
                    j = s(j, rzcVar.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(rzcVar.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final dpd r0(String str) {
        if (str == null) {
            return null;
        }
        return (dpd) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        boolean z = this.G0;
        byte b = 3;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            gce gceVar = new gce();
            gceVar.emoticon = wx3.c("⭐").concat(wx3.c("⭐"));
            gceVar.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gceVar, new ys6(this, b));
            return;
        }
        int i = 0;
        while (i < Math.min(arrayList.size(), 3)) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i == 2 ? arrayList.size() - 1 : i);
            if (z77.k4(document)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.b0(tq5.c(document), null, null, "webp", null, 1);
                sq5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.Z(tq5.b(z77.K1(document), document), null, null, null, "tgs", null, 1);
                sq5.z().J(imageReceiver2, null);
            }
            i++;
        }
    }

    public final void r2(fac facVar, boolean z) {
        if (facVar != null) {
            TLRPC.Document J0 = z77.J0(facVar);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = J0.attributes.get(i);
                    if (jvbVar instanceof pvb) {
                        q6c q6cVar = jvbVar.stickerset;
                        if (!(q6cVar instanceof z6c)) {
                            str = q6cVar.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            dpd dpdVar = (dpd) this.R.get(str);
            if (dpdVar == null) {
                if (z) {
                    pm.h3(new dk6(this, facVar, str, (byte) 13));
                    return;
                } else {
                    s2(facVar, str);
                    return;
                }
            }
            int size = dpdVar.documents.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.Document document = dpdVar.documents.get(i3);
                if (document.id == J0.id && document.dc_id == J0.dc_id) {
                    facVar.stickerVerified = 1;
                    return;
                }
            }
        }
    }

    public final void s1(szc szcVar) {
        rzc rzcVar;
        TLRPC.PhotoSize y;
        if (szcVar == null || (rzcVar = szcVar.set) == null || (y = le4.y(rzcVar.thumbs, 90, false, null, false)) == null) {
            return;
        }
        TLRPC.Document document = szcVar.cover;
        if (document == null) {
            if (szcVar.covers.isEmpty()) {
                return;
            } else {
                document = szcVar.covers.get(0);
            }
        }
        tq5 k = tq5.k(y, document, szcVar.set.thumb_version);
        if (k != null) {
            getFileLoader().Y(k, szcVar, k.p == 1 ? "tgs" : "webp", 3, 1);
        }
    }

    public final void s2(fac facVar, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(facVar);
        fce fceVar = new fce();
        fceVar.stickerset = z77.n1(facVar);
        getConnectionsManager().sendRequest(fceVar, new tt6(this, str, (byte) 0));
    }

    public final String t0(long j) {
        dpd dpdVar = (dpd) this.M.f(j);
        if (dpdVar != null) {
            return dpdVar.set.short_name;
        }
        bm6[] bm6VarArr = this.x0;
        szc szcVar = (szc) bm6VarArr[0].f(j);
        if (szcVar != null) {
            return szcVar.set.short_name;
        }
        szc szcVar2 = (szc) bm6VarArr[1].f(j);
        if (szcVar2 != null) {
            return szcVar2.set.short_name;
        }
        return null;
    }

    public final void t1(dpd dpdVar) {
        rzc rzcVar;
        TLRPC.PhotoSize y;
        ArrayList<TLRPC.Document> arrayList;
        tq5 k;
        if (dpdVar == null || (rzcVar = dpdVar.set) == null || (y = le4.y(rzcVar.thumbs, 90, false, null, false)) == null || (arrayList = dpdVar.documents) == null || arrayList.isEmpty() || (k = tq5.k(y, arrayList.get(0), dpdVar.set.thumb_version)) == null) {
            return;
        }
        getFileLoader().Y(k, dpdVar, k.p == 1 ? "tgs" : "webp", 3, 1);
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        return i == 3 ? arrayListArr[2] : arrayListArr[i];
    }

    public final void u1(int i, zkd zkdVar, Runnable runnable) {
        final bm6 bm6Var;
        final zkd zkdVar2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (zkdVar.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), zkdVar.hash2, runnable);
            return;
        }
        cw6 cw6Var = this;
        int i4 = i;
        bm6 bm6Var2 = new bm6();
        int i5 = 0;
        while (i5 < zkdVar.sets.size()) {
            final rzc rzcVar = zkdVar.sets.get(i5);
            dpd dpdVar = (dpd) cw6Var.M.f(rzcVar.id);
            if (dpdVar != null) {
                rzc rzcVar2 = dpdVar.set;
                if (rzcVar2.hash == rzcVar.hash) {
                    rzcVar2.archived = rzcVar.archived;
                    rzcVar2.installed = rzcVar.installed;
                    rzcVar2.official = rzcVar.official;
                    bm6Var2.k(rzcVar2.id, dpdVar);
                    arrayList.add(dpdVar);
                    if (bm6Var2.m() == zkdVar.sets.size()) {
                        cw6Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), zkdVar.hash2, null);
                    }
                    bm6Var = bm6Var2;
                    zkdVar2 = zkdVar;
                    i3 = i5;
                    i5 = i3 + 1;
                    bm6Var2 = bm6Var;
                    zkdVar = zkdVar2;
                }
            }
            arrayList.add(null);
            fce fceVar = new fce();
            a7c a7cVar = new a7c();
            fceVar.stickerset = a7cVar;
            a7cVar.id = rzcVar.id;
            a7cVar.access_hash = rzcVar.access_hash;
            ConnectionsManager connectionsManager = cw6Var.getConnectionsManager();
            final int i6 = i4;
            final cw6 cw6Var2 = cw6Var;
            bm6Var = bm6Var2;
            zkdVar2 = zkdVar;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: iv6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    pm.h3(new wm3(cw6.this, tLObject, arrayList, i3, bm6Var, rzcVar, zkdVar2, i6));
                }
            };
            cw6Var = cw6Var2;
            i4 = i6;
            connectionsManager.sendRequest(fceVar, requestDelegate);
            i5 = i3 + 1;
            bm6Var2 = bm6Var;
            zkdVar = zkdVar2;
        }
        runnable.run();
    }

    public final boolean v() {
        return (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) ? false : true;
    }

    public final void v1(String str, boolean z, dpd dpdVar, boolean z2, int i) {
        pm.h3(new ut6(this, str, (byte) 5));
        Utilities.d.b(new mv6(this, z2, dpdVar, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        pm.h3(new bt6(this, z, (byte) 1));
        Utilities.d.b(new Runnable() { // from class: dv6
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0033, code lost:
            
                if (r4 == 0) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0025, code lost:
            
                if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r8) < 3600) goto L23;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j3;
                boolean z4;
                cw6 cw6Var;
                boolean z5;
                boolean z6;
                long j4;
                int i3;
                cw6 cw6Var2 = cw6.this;
                boolean z7 = z3;
                ArrayList arrayList3 = arrayList;
                int i4 = i;
                long j5 = j;
                boolean z8 = z;
                if (z7) {
                    j3 = arrayList3 != null ? 0L : 0L;
                    z4 = z8;
                    cw6Var = cw6Var2;
                    pm.i3(new q71(cw6Var, arrayList3, j5, z4), (arrayList3 != null || z7) ? j3 : 1000L);
                    if (arrayList3 == null) {
                        return;
                    }
                } else {
                    j3 = 0;
                    if (arrayList3 == null) {
                    }
                    z4 = z8;
                    cw6Var = cw6Var2;
                }
                Object[] objArr = 0;
                boolean z9 = z2;
                if (arrayList3 == null) {
                    cw6 cw6Var3 = cw6Var;
                    pm.h3(new st6(cw6Var3, z4, i4, objArr == true ? 1 : 0));
                    cw6Var3.L1(z4, null, null, i4, 0L, z9);
                    return;
                }
                cw6 cw6Var4 = cw6Var;
                try {
                    final ArrayList arrayList4 = new ArrayList();
                    final bm6 bm6Var = new bm6();
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        szc szcVar = (szc) arrayList3.get(i5);
                        arrayList4.add(szcVar);
                        bm6Var.k(szcVar.set.id, szcVar);
                    }
                    final ArrayList arrayList5 = arrayList2;
                    if (z7) {
                        z5 = z4;
                        z6 = z9;
                        j4 = j5;
                        i3 = i4;
                    } else {
                        z5 = z4;
                        z6 = z9;
                        j4 = j5;
                        i3 = i4;
                        cw6Var4.L1(z5, arrayList4, arrayList5, i3, j4, z6);
                        cw6Var4 = cw6Var4;
                    }
                    final int i6 = i3;
                    final boolean z10 = z6;
                    final long j6 = j4;
                    final boolean z11 = z5;
                    final cw6 cw6Var5 = cw6Var4;
                    pm.h3(new Runnable() { // from class: rt6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cw6 cw6Var6 = cw6.this;
                            ArrayList[] arrayListArr = cw6Var6.y0;
                            boolean z12 = z11;
                            arrayListArr[z12 ? 1 : 0] = arrayList5;
                            cw6Var6.x0[z12 ? 1 : 0] = bm6Var;
                            cw6Var6.w0[z12 ? 1 : 0] = arrayList4;
                            cw6Var6.t0[z12 ? 1 : 0] = j6;
                            cw6Var6.u0[z12 ? 1 : 0] = i6;
                            cw6Var6.v0 = z10;
                            cw6Var6.d1(z12 ? 6 : 3, true, false);
                            cw6Var6.getNotificationCenter().k(z12 ? ws7.C0 : ws7.B0, new Object[0]);
                        }
                    });
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        });
    }

    public final void x(boolean z) {
        byte b = 0;
        if (z) {
            this.x = 0;
            int[] iArr = this.u0;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        Z0(false, true, false, 2);
        Z0(false, true, false, 3);
        Z0(false, false, true, 7);
        A();
        z();
        D();
        if (!this.c && (!this.d || Math.abs((System.currentTimeMillis() / 1000) - this.e) >= 3600)) {
            I0(true, false, null);
        }
        if (!this.I && (this.H == null || Math.abs((System.currentTimeMillis() / 1000) - this.J) >= 3600)) {
            V0(true);
        }
        C();
        F();
        if (getUserConfig().h0 != null) {
            String str = getUserConfig().h0;
            dpd r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            fce fceVar = new fce();
            fceVar.stickerset = new y6c();
            getConnectionsManager().sendRequest(fceVar, new ys6(this, b));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        v1d v1dVar;
        if (getUserConfig().Z) {
            zhf userConfig = getUserConfig();
            int i = z ? userConfig.J : userConfig.I;
            int max = i != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i) : 60;
            ArrayList arrayList = z ? this.o1 : this.n1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    v1dVar = null;
                    break;
                }
                v1dVar = (v1d) arrayList.get(i3);
                if (v1dVar.peer.user_id == j) {
                    break;
                } else {
                    i3++;
                }
            }
            if (v1dVar == null) {
                v1dVar = new v1d();
                wnc wncVar = new wnc();
                v1dVar.peer = wncVar;
                wncVar.user_id = j;
                arrayList.add(v1dVar);
            }
            v1dVar.rating = Math.exp(max / getMessagesController().X2) + v1dVar.rating;
            Collections.sort(arrayList, new ic6((byte) 10));
            if (arrayList.size() > 20) {
                of4.w(1, arrayList);
            }
            getMessagesStorage().a.b(new uu6(this, j, z ? 3 : 1, v1dVar.rating));
            getNotificationCenter().k(z ? ws7.W0 : ws7.V0, new Object[0]);
        }
    }

    public final void x1(final pnd pndVar, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<fac> arrayList;
        if (n21.a) {
            ArrayList<fac> arrayList2 = pndVar.messages;
            int size = arrayList2 != null ? arrayList2.size() : 0;
            StringBuilder sb = new StringBuilder("process load media messagesCount ");
            sb.append(size);
            sb.append(" did ");
            j4 = j;
            sb.append(j4);
            sb.append(" topicId ");
            sb.append(j3);
            sb.append(" count = ");
            i9 = i;
            i10 = i3;
            os2.w(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            os2.w(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            os2.w(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            qe4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = pndVar.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (pndVar.messages.size() <= 1 && i4 != 0)) && !nth.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
        } else {
            if (i6 == 0) {
                sq5.T(pndVar.messages);
                getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                getMessagesStorage().a.b(new ou6(this, i4, pndVar.messages, z2, j, i3, i5, j3));
            }
            Utilities.g.b(new Runnable() { // from class: tv6
                @Override // java.lang.Runnable
                public final void run() {
                    pnd pndVar2;
                    cw6 cw6Var;
                    bm6 bm6Var = new bm6();
                    int i13 = 0;
                    while (true) {
                        pndVar2 = pndVar;
                        if (i13 >= pndVar2.users.size()) {
                            break;
                        }
                        s8d s8dVar = pndVar2.users.get(i13);
                        bm6Var.k(s8dVar.id, s8dVar);
                        i13++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        int size2 = pndVar2.messages.size();
                        cw6Var = cw6.this;
                        if (i14 >= size2) {
                            break;
                        }
                        z77 z77Var = new z77(cw6Var.currentAccount, pndVar2.messages.get(i14), bm6Var, (bm6) null, true, false);
                        z77Var.R();
                        arrayList3.add(z77Var);
                        i14++;
                    }
                    cw6Var.getFileLoader().m(arrayList3);
                    boolean z3 = i6;
                    long j5 = j;
                    ku6 ku6Var = new ku6(cw6Var, pndVar2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                    if (cw6Var.getMessagesController().o4.z(j5)) {
                        cw6Var.getMessagesStorage().a.b(new dk6(cw6Var, arrayList3, ku6Var, (byte) 9));
                    } else {
                        ku6Var.run();
                    }
                }
            });
        }
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            dpd r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (this.s0 || System.currentTimeMillis() - getUserConfig().m0 < 86400000) {
            return;
        }
        this.s0 = true;
        fce fceVar = new fce();
        fceVar.stickerset = new x6c();
        getConnectionsManager().sendRequest(fceVar, new ys6(this, (byte) 6));
    }

    public final void y0(long j) {
        s8d b22;
        if (!getUserConfig().Z || !nth.D(j) || (b22 = getMessagesController().b2(Long.valueOf(j))) == null || b22.bot || b22.self) {
            return;
        }
        getMessagesStorage().a.b(new cu6(this, j, (byte) 3));
    }

    public final void y1(ukb ukbVar, long j, int i, boolean z) {
        boolean z2;
        if (ukbVar != null && i != 0) {
            this.b = ukbVar;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        byte b = 0;
        if (ukbVar != null) {
            if (!z) {
                getMessagesStorage().s1(ukbVar.users, null, true, true);
            }
            getMessagesController().o4(ukbVar.users, z);
            pm.h3(new rv6(this, b));
            z2 = false;
            for (int i3 = 0; i3 < ukbVar.bots.size(); i3++) {
                if (ukbVar.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    ukbVar.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new bb7((Object) this, (Object) ukbVar, j, i, (byte) 8));
        } else if (z2 || Math.abs((System.currentTimeMillis() / 1000) - i) >= 3600) {
            I0(false, true, null);
        }
    }

    public final void z() {
        if (this.A0[1]) {
            return;
        }
        if (!this.B0[1] || Math.abs((System.currentTimeMillis() / 1000) - this.u0[1]) >= 3600) {
            O0(true, true);
        }
    }

    public final void z1(gkd gkdVar, int i, boolean z) {
        if (gkdVar != null) {
            this.H = gkdVar;
            this.J = i;
            getMessagesController().o4(gkdVar.users, z);
            pm.h3(new rv6(this, (byte) 2));
        }
        if (!z) {
            if (gkdVar != null) {
                getMessagesStorage().a.b(new t85((Object) this, (Object) gkdVar, i, (byte) 9));
            }
            this.I = false;
        } else if (gkdVar == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            V0(false);
        } else {
            this.I = false;
        }
    }
}
