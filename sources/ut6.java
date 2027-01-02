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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ut6 extends ih0 {
    public static final Pattern X1 = Pattern.compile("\\*\\*(.+?)\\*\\*");
    public static final Pattern Y1 = Pattern.compile("__(.+?)__");
    public static final Pattern Z1 = Pattern.compile("\\|\\|(.+?)\\|\\|");
    public static final Pattern a2 = Pattern.compile("~~(.+?)~~");
    public static final String b2 = "org.telegram.messenger.SHORTCUT_SHARE";
    public static volatile ut6[] c2 = new ut6[4];
    public static final Object[] d2 = new Object[4];
    public static Paint e2;
    public static Paint f2;
    public static RectF g2;
    private static Path h2;
    public static final boolean i2;
    public static final ia6 j2;
    public static final Pattern k2;
    public final boolean[] A0;
    public boolean A1;
    public final boolean[] B0;
    public final HashMap B1;
    public dsb C0;
    public final xj6 C1;
    public final im9 D0;
    public final HashMap D1;
    public final ArrayList E0;
    public final xj6 E1;
    public final ArrayList F0;
    public final HashMap F1;
    public boolean G0;
    public final HashSet G1;
    public kkd H;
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
    public final xj6[] L;
    public final boolean[] L0;
    public boolean L1;
    public final xj6 M;
    public final HashSet M0;
    public boolean M1;
    public final xj6 N;
    public boolean N0;
    public boolean N1;
    public final ArrayList O;
    public final HashMap O0;
    public boolean O1;
    public final ArrayList P;
    public int P0;
    public vtb P1;
    public final xj6 Q;
    public int Q0;
    public vtb Q1;
    public final ConcurrentHashMap R;
    public long R0;
    public vtb R1;
    public jpd S;
    public long S0;
    public vtb S1;
    public jpd T;
    public long T0;
    public boolean T1;
    public final HashMap U;
    public a69 U0;
    public final xj6 U1;
    public final xj6 V;
    public int V0;
    public final HashMap V1;
    public final HashSet W;
    public int W0;
    public final LruCache W1;
    public final xj6 X;
    public w8d X0;
    public final Runnable[] Y;
    public jlb Y0;
    public final boolean[] Z;
    public int Z0;
    public long a;
    public final boolean[] a0;
    public final int[] a1;
    public mfb b;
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
    public xj6 g0;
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
    public final xj6 t1;
    public final int[] u0;
    public final xj6 u1;
    public boolean v0;
    public SharedPreferences v1;
    public boolean w;
    public final ArrayList[] w0;
    public final xj6 w1;
    public int x;
    public final xj6[] x0;
    public final xj6 x1;
    public boolean y;
    public final ArrayList[] y0;
    public final xj6 y1;
    public final ArrayList[] z0;
    public final SharedPreferences z1;

    static {
        for (int i = 0; i < 4; i++) {
            d2[i] = new Object();
        }
        i2 = true;
        j2 = new ia6((byte) 9);
        k2 = Pattern.compile("(?<![A-Za-z0-9_+/=:-])(?:-?[0-9]{1,10}:[0-9a-fA-F]{64}|[A-Za-z0-9_+/-]{48})(?![A-Za-z0-9_+/=:-])");
    }

    public ut6(int i) {
        super(i);
        SharedPreferences l;
        String key;
        long longValue;
        SerializedData serializedData;
        boolean z;
        this.b = new mfb();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new HashMap();
        boolean z2 = false;
        byte b = 1;
        this.K = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(0), new ArrayList(), new ArrayList(), new ArrayList()};
        this.L = new xj6[]{new xj6(), new xj6(), new xj6(), new xj6(), new xj6(), new xj6()};
        this.M = new xj6();
        this.N = new xj6();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new xj6();
        this.R = new ConcurrentHashMap(100, 1.0f, 1);
        this.S = null;
        this.T = null;
        this.U = new HashMap();
        this.V = new xj6();
        this.W = new HashSet();
        this.X = new xj6();
        this.Y = new Runnable[7];
        this.Z = new boolean[7];
        this.a0 = new boolean[7];
        this.b0 = new long[7];
        this.c0 = new int[7];
        this.d0 = new HashMap();
        this.e0 = new HashMap();
        this.f0 = new int[7];
        this.g0 = new xj6();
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
        this.x0 = new xj6[]{new xj6(), new xj6()};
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
        this.t1 = new xj6();
        this.u1 = new xj6();
        this.w1 = new xj6();
        this.x1 = new xj6();
        this.y1 = new xj6();
        this.B1 = new HashMap();
        this.C1 = new xj6();
        this.D1 = new HashMap();
        this.E1 = new xj6();
        this.F1 = new HashMap();
        this.G1 = new HashSet();
        this.H1 = false;
        this.I1 = new ArrayList();
        this.J1 = new ArrayList();
        this.K1 = new ArrayList();
        this.T1 = false;
        this.U1 = new xj6();
        this.V1 = new HashMap();
        this.W1 = new LruCache(25);
        if (this.currentAccount == 0) {
            l = a.b.getSharedPreferences("drafts", 0);
            this.z1 = l;
        } else {
            l = op1.l(new StringBuilder("drafts"), this.currentAccount, a.b, 0);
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
                    ysb TLdeserialize = ysb.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    if (TLdeserialize != null) {
                        xj6 xj6Var = (xj6) this.x1.f(longValue);
                        if (xj6Var == null) {
                            xj6Var = new xj6();
                            this.x1.k(longValue, xj6Var);
                        }
                        xj6Var.k(key.startsWith("t_") ? Utilities.B(key.substring(key.lastIndexOf(95) + 1)).longValue() : 0L, TLdeserialize);
                    }
                    serializedData.cleanup();
                }
            }
            a9c TLdeserialize2 = a9c.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            if (TLdeserialize2 != null) {
                pvd.b(TLdeserialize2, serializedData, getUserConfig().n);
                xj6 xj6Var2 = (xj6) this.y1.f(longValue);
                if (xj6Var2 == null) {
                    xj6Var2 = new xj6();
                    this.y1.k(longValue, xj6Var2);
                }
                xj6Var2.k(z ? Utilities.A(key.substring(key.lastIndexOf(95) + 1)).intValue() : 0, TLdeserialize2);
                if (TLdeserialize2.reply_to != null) {
                    arrayList.add(TLdeserialize2);
                }
            }
            serializedData.cleanup();
        }
        if (!arrayList.isEmpty()) {
            getMessagesStorage().a.b(new js6(this, arrayList, b));
        }
        f1("tg_placeholders_android", false, true);
        SharedPreferences l2 = op1.l(new StringBuilder("emojithemes_config_"), this.currentAccount, a.b, 0);
        int i3 = l2.getInt("count", 0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ae2(oz3.b(this.currentAccount)));
        for (int i4 = 0; i4 < i3; i4++) {
            SerializedData serializedData2 = new SerializedData(Utilities.w(l2.getString("theme_" + i4, "")));
            try {
                oz3 c = oz3.c(this.currentAccount, i1d.a(serializedData2, serializedData2.readInt32(true), true));
                if (c.f.size() >= 4) {
                    arrayList2.add(new ae2(c));
                }
                le2.s.b(new qt4(this, arrayList2, z2, b3));
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        Y0(false);
        J0(false);
        J0(true);
        this.D0 = new im9(this.currentAccount);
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
                wcc wccVar = (wcc) arrayList.get(i3);
                int i4 = wccVar.offset;
                if (z) {
                    if (i4 >= i) {
                        continue;
                    }
                    if (i4 + wccVar.length <= i) {
                        return true;
                    }
                } else {
                    if (i4 > i) {
                        continue;
                    }
                    if (i4 + wccVar.length <= i) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean B0(pxb pxbVar) {
        if (pxbVar != null) {
            return pxbVar.tone == null && TextUtils.isEmpty(pxbVar.to_lang) && !pxbVar.emojify;
        }
        return true;
    }

    public static boolean C0(int i, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            String o = tm6.o(j, i == 0 ? "sdid_" : "bdid_");
            List l = fia.l(a.b, 4);
            for (int i3 = 0; i3 < l.size(); i3++) {
                if (((aia) l.get(i3)).b.equals(o)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharacterStyle M(CharacterStyle characterStyle, ute uteVar, ute uteVar2, boolean z) {
        ute uteVar3 = new ute(uteVar);
        if (uteVar2 != null) {
            if (z) {
                uteVar3.c(uteVar2);
            } else {
                uteVar3.a = uteVar2.a;
                uteVar3.d = uteVar2.d;
            }
        }
        if (characterStyle instanceof vte) {
            return new vte(uteVar3, 0);
        }
        if (characterStyle instanceof fff) {
            return new fff(((fff) characterStyle).getURL(), uteVar3);
        }
        return null;
    }

    public static boolean N(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            wcc wccVar = (wcc) arrayList.get(i);
            wcc wccVar2 = (wcc) arrayList2.get(i);
            if (wccVar.getClass() != wccVar2.getClass() || wccVar.offset != wccVar2.offset || wccVar.length != wccVar2.length || !TextUtils.equals(wccVar.url, wccVar2.url) || !TextUtils.equals(wccVar.language, wccVar2.language) || (((wccVar instanceof xcc) && ((xcc) wccVar).user_id != ((xcc) wccVar2).user_id) || (((wccVar instanceof odc) && ((odc) wccVar).user_id != ((odc) wccVar2).user_id) || ((wccVar instanceof fdc) && ((fdc) wccVar).document_id != ((fdc) wccVar2).document_id)))) {
                return false;
            }
        }
        return true;
    }

    public static void P1(ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            a9c a9cVar = (a9c) arrayList.get(i);
            if (a9cVar == null || (a9cVar instanceof mgc) || (a9cVar.action instanceof vac)) {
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
                    arrayList.add(zpc.a(serializedData, serializedData.readInt32(true), true));
                } catch (Throwable th) {
                    xc4.g(th, true);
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
                wcc wccVar = (wcc) arrayList.get(i);
                if (wccVar instanceof fdc) {
                    fdc fdcVar = (fdc) wccVar;
                    int i3 = wccVar.offset;
                    int i4 = wccVar.length + i3;
                    if (i3 < i4 && i4 <= spannable.length()) {
                        spannable.setSpan(fdcVar.document != null ? new pn(fdcVar.document, fontMetricsInt) : new pn(fdcVar.document_id, fontMetricsInt), i3, i4, 33);
                    }
                }
            }
        }
    }

    public static k5c c0(uzc uzcVar) {
        if (uzcVar == null) {
            return null;
        }
        k5c k5cVar = new k5c();
        k5cVar.id = uzcVar.id;
        k5cVar.access_hash = uzcVar.access_hash;
        return k5cVar;
    }

    public static b5c d0(dsb dsbVar, String str) {
        b5c b5cVar = new b5c();
        izb izbVar = new izb((byte) 0);
        b5cVar.document = izbVar;
        izbVar.id = dsbVar.id;
        izbVar.access_hash = dsbVar.access_hash;
        izbVar.file_reference = dsbVar.file_reference;
        b5cVar.emoji = str;
        return b5cVar;
    }

    public static void e(int i, int i3, int i4, ArrayList arrayList) {
        if ((i & 256) != 0) {
            sdc sdcVar = new sdc();
            sdcVar.offset = i3;
            sdcVar.length = i4 - i3;
            arrayList.add(sdcVar);
        }
        if ((i & 1) != 0) {
            bdc bdcVar = new bdc();
            bdcVar.offset = i3;
            bdcVar.length = i4 - i3;
            arrayList.add(bdcVar);
        }
        if ((i & 2) != 0) {
            mdc mdcVar = new mdc();
            mdcVar.offset = i3;
            mdcVar.length = i4 - i3;
            arrayList.add(mdcVar);
        }
        if ((i & 4) != 0) {
            edc edcVar = new edc();
            edcVar.offset = i3;
            edcVar.length = i4 - i3;
            arrayList.add(edcVar);
        }
        if ((i & 8) != 0) {
            tdc tdcVar = new tdc();
            tdcVar.offset = i3;
            tdcVar.length = i4 - i3;
            arrayList.add(tdcVar);
        }
        if ((i & 16) != 0) {
            wdc wdcVar = new wdc();
            wdcVar.offset = i3;
            wdcVar.length = i4 - i3;
            arrayList.add(wdcVar);
        }
    }

    public static ut6 e0(int i) {
        ut6 ut6Var;
        ut6 ut6Var2 = c2[i];
        if (ut6Var2 != null) {
            return ut6Var2;
        }
        synchronized (d2) {
            ut6Var = c2[i];
            if (ut6Var == null) {
                ut6[] ut6VarArr = c2;
                ut6 ut6Var3 = new ut6(i);
                ut6VarArr[i] = ut6Var3;
                ut6Var = ut6Var3;
            }
        }
        return ut6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(vte vteVar, int i, int i3, Spannable spannable, boolean z) {
        ute uteVar;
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
                    ute uteVar2 = vteVar != null ? vteVar.b : new ute();
                    if (characterStyle instanceof vte) {
                        uteVar = ((vte) characterStyle).b;
                    } else if (characterStyle instanceof fff) {
                        uteVar = ((fff) characterStyle).a;
                        if (uteVar == null) {
                            uteVar = new ute();
                        }
                    } else {
                        i8++;
                        i7 = 0;
                    }
                    if (uteVar != null) {
                        int spanStart = spannable.getSpanStart(characterStyle);
                        int spanEnd = spannable.getSpanEnd(characterStyle);
                        spannable.removeSpan(characterStyle);
                        if (spanStart <= i5) {
                            if (spanStart != i5) {
                                spannable.setSpan(M(characterStyle, uteVar, null, z), spanStart, i5, 33);
                            }
                            if (spanEnd > i5) {
                                if (vteVar != null) {
                                    spannable.setSpan(M(characterStyle, uteVar, uteVar2, z), i5, Math.min(spanEnd, i6), 33);
                                }
                                i4 = spanEnd;
                                if (spanEnd >= i6) {
                                    if (spanEnd != i6) {
                                        spannable.setSpan(M(characterStyle, uteVar, null, z), i6, spanEnd, 33);
                                    }
                                    if (i6 > spanStart && spanEnd <= i5) {
                                        if (vteVar != null) {
                                            spannable.setSpan(M(characterStyle, uteVar, uteVar2, z), spanStart, Math.min(spanEnd, i6), 33);
                                        }
                                        i5 = i4;
                                        i6 = spanStart;
                                    }
                                }
                                i5 = i4;
                            }
                        } else if (i6 > spanEnd) {
                            spannable.setSpan(M(characterStyle, uteVar, uteVar2, z), spanStart, spanEnd, 33);
                            if (vteVar != null) {
                                spannable.setSpan(new vte(new ute(uteVar2), i7), spanEnd, i6, 33);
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
            if (vteVar == null || i5 >= i6 || i5 >= spannable.length()) {
                return;
            }
            spannable.setSpan(vteVar, i5, Math.min(spannable.length(), i6), 33);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static void g(n57 n57Var, Spannable spannable) {
        j(n57Var.k.entities, n57Var.v, spannable, -1);
    }

    public static void h(ysb ysbVar, SpannableString spannableString) {
        j(ysbVar.entities, ysbVar.message, spannableString, jq7.m4);
    }

    public static CharSequence h2(int i, int i3, CharSequence charSequence) {
        return charSequence instanceof SpannableStringBuilder ? charSequence.subSequence(i, i3) : charSequence instanceof SpannedString ? ((SpannedString) charSequence).subSequence(i, i3) : TextUtils.substring(charSequence, i, i3);
    }

    public static void i(ArrayList arrayList, CharSequence charSequence, Spannable spannable) {
        j(arrayList, charSequence, spannable, -1);
    }

    public static int i0(a9c a9cVar) {
        if (a9cVar == null) {
            return -1;
        }
        fec s1 = n57.s1(a9cVar);
        if (s1 instanceof bfc) {
            return 8;
        }
        if (s1 instanceof zec) {
            return 0;
        }
        if (!(s1 instanceof kec)) {
            if (!a9cVar.entities.isEmpty()) {
                for (int i = 0; i < a9cVar.entities.size(); i++) {
                    wcc wccVar = a9cVar.entities.get(i);
                    if ((wccVar instanceof ydc) || (wccVar instanceof udc) || (wccVar instanceof jdc)) {
                        return 3;
                    }
                }
            }
            return -1;
        }
        dsb dsbVar = s1.document;
        if (dsbVar == null) {
            return -1;
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (int i3 = 0; i3 < dsbVar.attributes.size(); i3++) {
            esb esbVar = dsbVar.attributes.get(i3);
            if (esbVar instanceof psb) {
                z = esbVar.round_message;
                z3 = !z;
                z2 = z;
            } else if (esbVar instanceof fsb) {
                z4 = true;
            } else if (esbVar instanceof gsb) {
                z = esbVar.voice;
                z6 = !z;
            } else if (esbVar instanceof msb) {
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
        for (vte vteVar : (vte[]) spannable.getSpans(0, spannable.length(), vte.class)) {
            spannable.removeSpan(vteVar);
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
                    wcc wccVar = (wcc) arrayList.get(i10);
                    if (wccVar != null) {
                        arrayList3.add(wccVar);
                    }
                }
                Collections.sort(arrayList3, new ia6((byte) 14));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i11 = 0;
                int i12 = 0;
                loop3: while (true) {
                    if (i11 < size2) {
                        wcc wccVar2 = (wcc) arrayList3.get(i11);
                        if (wccVar2.length <= 0 || (i6 = wccVar2.offset) < 0 || i6 >= charSequence.length() || (wccVar2 instanceof fdc)) {
                            i3 = i8;
                            i5 = i9;
                        } else {
                            ute uteVar = new ute();
                            int i13 = wccVar2.offset;
                            uteVar.b = i13;
                            uteVar.c = Math.min(wccVar2.length, charSequence.length() - uteVar.b) + i13;
                            if (wccVar2 instanceof sdc) {
                                i7 = 256;
                                uteVar.a = 256;
                            } else if (wccVar2 instanceof tdc) {
                                i7 = 8;
                                uteVar.a = 8;
                            } else if (wccVar2 instanceof wdc) {
                                i7 = 16;
                                uteVar.a = 16;
                            } else if (wccVar2 instanceof bdc) {
                                uteVar.a = i8;
                                i7 = i8;
                            } else if (wccVar2 instanceof mdc) {
                                i7 = 2;
                                uteVar.a = 2;
                            } else if ((wccVar2 instanceof edc) || (wccVar2 instanceof rdc)) {
                                i7 = 4;
                                uteVar.a = 4;
                            } else {
                                if (wccVar2 instanceof odc) {
                                    uteVar.a = 64;
                                    uteVar.d = wccVar2;
                                } else if (wccVar2 instanceof xcc) {
                                    uteVar.a = 64;
                                    uteVar.d = wccVar2;
                                } else {
                                    i7 = 128;
                                    uteVar.a = 128;
                                    uteVar.d = wccVar2;
                                }
                                i7 = 64;
                            }
                            if (wccVar2 instanceof udc) {
                                i7 |= 1024;
                                uteVar.a = i7;
                            }
                            uteVar.a = i7 & i;
                            int size3 = arrayList4.size();
                            int i14 = 0;
                            while (true) {
                                if (i14 >= size3) {
                                    i3 = i8;
                                    if (uteVar.b < uteVar.c) {
                                        i5 = 100;
                                        if (arrayList4.size() >= 100) {
                                            break;
                                        } else {
                                            arrayList4.add(uteVar);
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
                                    ute uteVar2 = (ute) arrayList4.get(i14);
                                    int i15 = uteVar.b;
                                    i3 = i8;
                                    int i16 = uteVar2.b;
                                    if (i15 > i16) {
                                        int i17 = uteVar2.c;
                                        if (i15 >= i17) {
                                            continue;
                                        } else if (uteVar.c >= i17) {
                                            if (arrayList4.size() >= i9) {
                                                break loop3;
                                            }
                                            ute uteVar3 = new ute(uteVar);
                                            uteVar3.c(uteVar2);
                                            uteVar3.c = uteVar2.c;
                                            i14++;
                                            arrayList4.add(i14, uteVar3);
                                            size3++;
                                            int i18 = uteVar.b;
                                            uteVar.b = uteVar2.c;
                                            uteVar2.c = i18;
                                        } else {
                                            if (arrayList4.size() > 98) {
                                                break loop3;
                                            }
                                            ute uteVar4 = new ute(uteVar);
                                            uteVar4.c(uteVar2);
                                            arrayList4.add(i14 + 1, uteVar4);
                                            ute uteVar5 = new ute(uteVar2);
                                            uteVar5.b = uteVar.c;
                                            i14 += 2;
                                            arrayList4.add(i14, uteVar5);
                                            size3 += 2;
                                            int i182 = uteVar.b;
                                            uteVar.b = uteVar2.c;
                                            uteVar2.c = i182;
                                        }
                                        i14++;
                                        i8 = i3;
                                        i9 = 100;
                                    } else {
                                        int i19 = uteVar.c;
                                        if (i16 >= i19) {
                                            continue;
                                        } else {
                                            int i20 = uteVar2.c;
                                            if (i19 == i20) {
                                                uteVar2.c(uteVar);
                                            } else if (i19 >= i20) {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                ute uteVar6 = new ute(uteVar);
                                                uteVar6.b = uteVar2.c;
                                                i14++;
                                                arrayList4.add(i14, uteVar6);
                                                size3++;
                                                uteVar2.c(uteVar);
                                            } else {
                                                if (arrayList4.size() >= 100) {
                                                    break loop3;
                                                }
                                                ute uteVar7 = new ute(uteVar2);
                                                uteVar7.c(uteVar);
                                                uteVar7.c = uteVar.c;
                                                i14++;
                                                arrayList4.add(i14, uteVar7);
                                                size3++;
                                                uteVar2.b = uteVar.c;
                                            }
                                            uteVar.c = i16;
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
                            ute uteVar8 = (ute) arrayList4.get(i21);
                            int i22 = uteVar8.b;
                            if (i22 >= 0 && i22 < (i4 = uteVar8.c) && i4 <= charSequence.length()) {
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
            ute uteVar9 = (ute) v0.get(i23);
            f(new vte(uteVar9, 0), uteVar9.b, uteVar9.c, spannable, i3);
        }
    }

    public static boolean k(pxb pxbVar, pxb pxbVar2) {
        return (B0(pxbVar) || B0(pxbVar2)) ? B0(pxbVar) == B0(pxbVar2) : pxbVar.emojify == pxbVar2.emojify && TextUtils.equals(pxbVar.to_lang, pxbVar2.to_lang) && hci.a(pxbVar.tone, pxbVar2.tone);
    }

    public static gfb m0(efb efbVar) {
        ArrayList<gfb> arrayList = efbVar.icons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            gfb gfbVar = arrayList.get(i);
            i++;
            gfb gfbVar2 = gfbVar;
            if (gfbVar2.name.equals("default_static")) {
                return gfbVar2;
            }
        }
        return null;
    }

    public static CharSequence m1(CharSequence charSequence, Pattern pattern, ArrayList arrayList, wv4 wv4Var) {
        wcc wccVar;
        URLSpan[] uRLSpanArr;
        CharSequence charSequence2 = charSequence;
        Matcher matcher = pattern.matcher(charSequence2);
        int i = 0;
        int i3 = 0;
        while (i <= matcher.regionEnd() && matcher.find(i)) {
            String group = matcher.group(1);
            boolean z = !(charSequence2 instanceof Spannable) || (uRLSpanArr = (URLSpan[]) ((Spannable) charSequence2).getSpans(matcher.start() - i3, matcher.end() - i3, URLSpan.class)) == null || uRLSpanArr.length <= 0;
            if (z) {
                wccVar = null;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    wcc wccVar2 = (wcc) arrayList.get(i4);
                    if ((wccVar2 instanceof rdc) || (wccVar2 instanceof edc)) {
                        int start = matcher.start() - i3;
                        int end = matcher.end() - i3;
                        int i5 = wccVar2.offset;
                        if (pm.D1(start, end, i5, wccVar2.length + i5)) {
                            z = false;
                            break;
                        }
                    } else {
                        if ((wccVar2 instanceof ydc) || (wccVar2 instanceof vdc)) {
                            int i6 = wccVar2.offset + wccVar2.length;
                            if (!pm.D1(matcher.start() - i3, matcher.start(1) - i3, wccVar2.offset, i6)) {
                                if (!pm.D1(matcher.end(1) - i3, matcher.end() - i3, wccVar2.offset, i6)) {
                                    continue;
                                } else if ((wccVar2 instanceof ydc) && i6 == matcher.end() - i3 && matcher.end(1) - i3 > wccVar2.offset) {
                                    wccVar = wccVar2;
                                }
                            }
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                wccVar = null;
            }
            if (z) {
                charSequence2 = ((Object) charSequence2.subSequence(0, matcher.start() - i3)) + group + ((Object) charSequence2.subSequence(matcher.end() - i3, charSequence2.length()));
                wcc wccVar3 = (wcc) wv4Var.j(null);
                wccVar3.offset = matcher.start() - i3;
                int length = group.length();
                wccVar3.length = length;
                int i7 = wccVar3.offset;
                int i8 = length + i7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    wcc wccVar4 = (wcc) arrayList.get(i9);
                    int i10 = wccVar4.offset;
                    if (i10 > i8) {
                        wccVar4.offset = i10 - 4;
                    } else if (i10 > i7) {
                        wccVar4.offset = i10 - 2;
                    }
                }
                if (wccVar != null) {
                    wccVar.length -= matcher.end() - matcher.end(1);
                    String substring = matcher.group().substring(matcher.end(1) - matcher.start());
                    String str = wccVar.url;
                    if (str != null && str.endsWith(substring)) {
                        String str2 = wccVar.url;
                        wccVar.url = str2.substring(0, str2.length() - substring.length());
                    }
                }
                arrayList.add(wccVar3);
                i3 += (matcher.end() - matcher.start()) - group.length();
                i = matcher.end();
            } else {
                i = matcher.start() + 1;
            }
        }
        return charSequence2;
    }

    public static void p1(ImageReceiver imageReceiver, vo5 vo5Var, String str) {
        if (a3i.e(8200)) {
            imageReceiver.y1 = "preload";
            imageReceiver.R(0);
            imageReceiver.b0(vo5Var, str, null, null, 0, 11);
        }
    }

    public static long q(int i, ArrayList arrayList) {
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int min = Math.min(i, arrayList.size());
        for (int i3 = 0; i3 < min; i3++) {
            dsb dsbVar = (dsb) arrayList.get(i3);
            if (dsbVar != null) {
                j = s(j, dsbVar.id);
            }
        }
        return j;
    }

    public static long s(long j, long j3) {
        long j4 = j ^ (j >>> 21);
        long j5 = j4 ^ (j4 << 35);
        return (j5 ^ (j5 >>> 4)) + j3;
    }

    public static long s0(dsb dsbVar) {
        if (dsbVar == null) {
            return -1L;
        }
        for (int i = 0; i < dsbVar.attributes.size(); i++) {
            esb esbVar = dsbVar.attributes.get(i);
            if ((esbVar instanceof msb) || (esbVar instanceof isb)) {
                a5c a5cVar = esbVar.stickerset;
                if (a5cVar instanceof k5c) {
                    return a5cVar.id;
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
                if (!((jpd) arrayList.get(i)).set.archived) {
                    j = s(j, r3.hash);
                }
            }
        }
        return j;
    }

    public static boolean u(a9c a9cVar) {
        boolean z = a9cVar instanceof TLRPC.TL_message_secret;
        if (!z || (!((n57.s1(a9cVar) instanceof zec) || n57.Z4(a9cVar) || n57.H3(a9cVar)) || n57.s1(a9cVar).ttl_seconds == 0 || n57.s1(a9cVar).ttl_seconds > 60)) {
            return (z || !(a9cVar instanceof lgc) || (!((n57.s1(a9cVar) instanceof zec) || (n57.s1(a9cVar) instanceof kec)) || n57.s1(a9cVar).ttl_seconds == 0)) && i0(a9cVar) != -1;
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
                wcc wccVar = (wcc) arrayList.get(i6);
                if (wccVar != null) {
                    arrayList3.add(wccVar);
                }
            }
            Collections.sort(arrayList3, new ia6((byte) 13));
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int[] iArr = new int[arrayList3.size() << 1];
            int size2 = arrayList3.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                wcc wccVar2 = (wcc) arrayList3.get(i8);
                if (wccVar2.length > 0 && (i3 = wccVar2.offset) >= 0 && i3 < charSequence.length()) {
                    int i9 = wccVar2.offset;
                    int min = Math.min(wccVar2.length, charSequence.length() - i9) + i9;
                    if (!(wccVar2 instanceof fdc)) {
                        ute uteVar = new ute();
                        uteVar.b = i9;
                        uteVar.c = min;
                        if (wccVar2 instanceof sdc) {
                            i4 = 256;
                            uteVar.a = 256;
                        } else if (wccVar2 instanceof tdc) {
                            i4 = 8;
                            uteVar.a = 8;
                        } else if (wccVar2 instanceof wdc) {
                            i4 = 16;
                            uteVar.a = 16;
                        } else if (wccVar2 instanceof bdc) {
                            uteVar.a = 1;
                            i4 = 1;
                        } else if (wccVar2 instanceof mdc) {
                            i4 = 2;
                            uteVar.a = 2;
                        } else if ((wccVar2 instanceof edc) || (wccVar2 instanceof rdc)) {
                            i4 = 4;
                            uteVar.a = 4;
                        } else {
                            if (wccVar2 instanceof odc) {
                                uteVar.a = 64;
                                uteVar.d = wccVar2;
                            } else if (wccVar2 instanceof xcc) {
                                uteVar.a = 64;
                                uteVar.d = wccVar2;
                            } else {
                                i4 = 128;
                                uteVar.a = 128;
                                uteVar.d = wccVar2;
                            }
                            i4 = 64;
                        }
                        if (wccVar2 instanceof udc) {
                            i4 |= 1024;
                            uteVar.a = i4;
                        }
                        uteVar.a = i4 & i;
                        arrayList4.add(uteVar);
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
                            ute uteVar2 = null;
                            int i14 = TLObject.FLAG_31;
                            for (int i15 = i5; i15 < size3; i15++) {
                                ute uteVar3 = (ute) arrayList4.get(i15);
                                if (uteVar3.b <= i12 && uteVar3.c >= i13) {
                                    if (uteVar2 == null) {
                                        uteVar2 = new ute();
                                        uteVar2.b = i12;
                                        uteVar2.c = i13;
                                    }
                                    uteVar2.a |= uteVar3.a;
                                    wcc wccVar3 = uteVar3.d;
                                    if (wccVar3 != null && (uteVar2.d == null || uteVar3.b > i14)) {
                                        uteVar2.d = wccVar3;
                                        i14 = uteVar3.b;
                                    }
                                }
                            }
                            if (uteVar2 != null) {
                                if (!arrayList2.isEmpty()) {
                                    ute uteVar4 = (ute) b50.g(1, arrayList2);
                                    if (uteVar4.c == uteVar2.b && uteVar4.a == uteVar2.a && uteVar4.d == uteVar2.d) {
                                        uteVar4.c = uteVar2.c;
                                    }
                                }
                                if (arrayList2.size() >= 1000) {
                                    arrayList2.clear();
                                    return arrayList2;
                                }
                                arrayList2.add(uteVar2);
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

    public static boolean w(efb efbVar, TLObject tLObject) {
        w8d w8dVar = tLObject instanceof w8d ? (w8d) tLObject : null;
        jlb jlbVar = tLObject instanceof jlb ? (jlb) tLObject : null;
        ArrayList<ofb> arrayList = efbVar.peer_types;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ofb ofbVar = arrayList.get(i);
            i++;
            ofb ofbVar2 = ofbVar;
            if (ofbVar2 == ofb.e && w8dVar != null && w8dVar.bot && w8dVar.id == efbVar.bot_id) {
                return true;
            }
            if (ofbVar2 == ofb.a && w8dVar != null && w8dVar.bot && w8dVar.id != efbVar.bot_id) {
                return true;
            }
            if (ofbVar2 == ofb.d && w8dVar != null && !w8dVar.bot) {
                return true;
            }
            if (ofbVar2 == ofb.c && jlbVar != null && !lc2.V(jlbVar)) {
                return true;
            }
            if (ofbVar2 == ofb.b && jlbVar != null && lc2.V(jlbVar)) {
                return true;
            }
        }
        return false;
    }

    public static String z0(a5c a5cVar) {
        if (a5cVar instanceof k5c) {
            return "id" + a5cVar.id + "access_hash" + a5cVar.access_hash;
        }
        if (a5cVar instanceof m5c) {
            return "short" + a5cVar.short_name;
        }
        if (a5cVar instanceof j5c) {
            return "empty";
        }
        if (a5cVar instanceof c5c) {
            return "animatedEmoji";
        }
        if (a5cVar instanceof i5c) {
            return "emojiGenericAnimations";
        }
        if (a5cVar instanceof f5c) {
            return "emojiChannelDefaultStatuses";
        }
        if (!(a5cVar instanceof d5c)) {
            return a5cVar instanceof l5c ? "premiumGifts" : a5cVar instanceof h5c ? "defaultTopicIcons" : a5cVar instanceof g5c ? "emojiDefaultStatuses" : a5cVar instanceof n5c ? "tonGifts" : "null";
        }
        return "dice" + ((d5c) a5cVar).emoticon;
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
    public final void A0(long j, int i, bv0 bv0Var) {
        Intent L;
        jlb O0;
        w8d w8dVar;
        w8d b22;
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
                xc4.g(e, z2);
                return;
            }
        } else {
            try {
                L = K(j);
            } catch (Exception e3) {
                e = e3;
                z2 = true;
                xc4.g(e, z2);
                return;
            }
        }
        Intent intent = L;
        if (intent == null) {
            if (bv0Var != null) {
                bv0Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (pth.B(j)) {
            eub c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
            if (c1 == null) {
                if (bv0Var != null) {
                    bv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
        } else if (pth.D(j)) {
            b22 = getMessagesController().b2(Long.valueOf(j));
        } else {
            if (!pth.y(j)) {
                if (bv0Var != null) {
                    bv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            }
            O0 = getMessagesController().O0(Long.valueOf(-j));
            w8dVar = null;
            if (w8dVar != null) {
                if (O0 == null) {
                    if (bv0Var != null) {
                        bv0Var.a(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                m = O0.title;
                cob cobVar = O0.photo;
                if (cobVar != null) {
                    fileLocation = cobVar.photo_small;
                    TLRPC.FileLocation fileLocation3 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation3;
                }
                str = m;
                fileLocation2 = null;
            } else if (i == i2) {
                m = hif.r(rd7.w1(this.currentAccount).b2(Long.valueOf(j)));
                u9d u9dVar = w8dVar.photo;
                if (u9dVar != null) {
                    fileLocation = u9dVar.photo_small;
                    TLRPC.FileLocation fileLocation32 = fileLocation;
                    str = m;
                    fileLocation2 = fileLocation32;
                }
                str = m;
                fileLocation2 = null;
            } else {
                if (hif.B(w8dVar)) {
                    M0 = md6.M0(2131745795, null);
                } else if (hif.D(w8dVar)) {
                    M0 = md6.M0(2131745430, null);
                } else {
                    m = wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                    u9d u9dVar2 = w8dVar.photo;
                    if (u9dVar2 != null) {
                        fileLocation = u9dVar2.photo_small;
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
                            } else if (w8dVar != null) {
                                if (w8dVar.bot) {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_bot));
                                } else {
                                    intent2.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(a.b, R.drawable.book_user));
                                }
                            } else if (!lc2.T(O0) || O0.megagroup) {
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
                        aia aiaVar = new aia();
                        aiaVar.a = context;
                        aiaVar.b = str2 + j;
                        aiaVar.e = str;
                        aiaVar.c = new Intent[]{intent};
                        if (bitmap != null) {
                            aiaVar.h = IconCompat.c(bitmap);
                        } else if (w8dVar != null) {
                            if (w8dVar.bot) {
                                aiaVar.h = IconCompat.d(a.b, R.drawable.book_bot);
                            } else {
                                aiaVar.h = IconCompat.d(a.b, R.drawable.book_user);
                            }
                        } else if (!lc2.T(O0) || O0.megagroup) {
                            aiaVar.h = IconCompat.d(a.b, R.drawable.book_group);
                        } else {
                            aiaVar.h = IconCompat.d(a.b, R.drawable.book_channel);
                        }
                        if (bv0Var != null) {
                            byte[] bArr = new byte[16];
                            Utilities.c.nextBytes(bArr);
                            String f = Utilities.f(bArr);
                            Intent intent3 = new Intent(a.b, (Class<?>) ShortcutResultReceiver.class);
                            intent3.putExtra("account", this.currentAccount);
                            intent3.putExtra("req_id", f);
                            pendingIntent = PendingIntent.getBroadcast(a.b, 0, intent3, 167772160);
                            this.s1.put(f, bv0Var);
                        } else {
                            pendingIntent = null;
                        }
                        Context context2 = a.b;
                        if (TextUtils.isEmpty(aiaVar.e)) {
                            throw new IllegalArgumentException("Shortcut must have a non-empty label");
                        }
                        Intent[] intentArr = aiaVar.c;
                        if (intentArr == null || intentArr.length == 0) {
                            throw new IllegalArgumentException("Shortcut must have an intent");
                        }
                        fia.s(context2, aiaVar, pendingIntent == null ? null : pendingIntent.getIntentSender());
                        return;
                    }
                    try {
                        getFileLoader().getClass();
                        bitmap = BitmapFactory.decodeFile(sc4.M(fileLocation2, null, true, true).toString());
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        bitmap = null;
                        xc4.g(th2, z2);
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
                        md0 md0Var = new md0(0, w8dVar);
                        if (hif.B(w8dVar)) {
                            md0Var.f(12);
                        } else {
                            md0Var.f(1);
                        }
                        md0Var.setBounds(0, 0, M, M);
                        md0Var.draw(canvas);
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
        w8dVar = b22;
        O0 = null;
        if (w8dVar != null) {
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
                ((tfb) arrayList2.get(i4)).positionInList = i4;
                hashMap.put(((tfb) arrayList2.get(i4)).reaction, (tfb) arrayList2.get(i4));
                if (!((tfb) arrayList2.get(i4)).inactive) {
                    arrayList3.add((tfb) arrayList2.get(i4));
                }
            }
            this.f = i;
        }
        this.x = i3;
        if (arrayList != null) {
            pm.h3(new kt6(this, (byte) 6));
        }
        this.w = false;
        if (!z) {
            getMessagesStorage().a.b(new hr6(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, (byte) 1));
        } else {
            System.currentTimeMillis();
            W0(false, Integer.valueOf(i));
        }
    }

    public final void B1(int i, ArrayList arrayList, boolean z, int i3, final boolean z2) {
        final ut6 ut6Var;
        final int i4;
        final ArrayList arrayList2;
        final boolean z3;
        final int i5;
        if (arrayList != null) {
            ut6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
            getMessagesStorage().a.b(new Runnable() { // from class: nt6
                @Override // java.lang.Runnable
                public final void run() {
                    ut6 ut6Var2 = ut6.this;
                    ArrayList arrayList3 = arrayList2;
                    try {
                        SQLiteDatabase sQLiteDatabase = ut6Var2.getMessagesStorage().b;
                        boolean z4 = z3;
                        byte b = i4;
                        int i6 = z4 ? ut6Var2.getMessagesController().d3 : (b == 3 || b == 7) ? jq7.d3 : b == 2 ? ut6Var2.getMessagesController().c3 : ut6Var2.getMessagesController().b3;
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
                            dsb dsbVar = (dsb) arrayList3.get(i8);
                            executeFast.requery();
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            int i9 = i8;
                            sb.append(dsbVar.id);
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
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dsbVar.getObjectSize());
                            dsbVar.serializeToStream(nativeByteBuffer);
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
                            sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + ((dsb) arrayList3.get(i6)).id + "' AND type = " + i7).stepThis().dispose();
                            i6++;
                        }
                        sQLiteDatabase.commitTransaction();
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
            });
        } else {
            ut6Var = this;
            i4 = i;
            arrayList2 = arrayList;
            z3 = z;
            i5 = i3;
        }
        if (i5 == 0) {
            pm.h3(new oq6(ut6Var, z3, i4, arrayList2));
        }
    }

    public final void C() {
        if (getUserConfig().f0 != null) {
            String str = getUserConfig().f0;
            jpd r0 = r0(str);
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
        lce lceVar = new lce();
        lceVar.stickerset = new l5c();
        getConnectionsManager().sendRequest(lceVar, new qq6(this, (byte) 6));
    }

    public final void C1(int i, ArrayList arrayList, boolean z, int i3, long j, Runnable runnable) {
        pm.h3(new wz2((Object) this, i, (byte) 24));
        Utilities.d.b(new dr6(this, z, arrayList, i3, j, i, runnable));
    }

    public final void D() {
        if (this.w || Math.abs((System.currentTimeMillis() / 1000) - this.x) < 3600) {
            return;
        }
        W0(true, null);
    }

    public final boolean D0(dsb dsbVar) {
        if (dsbVar == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.j0;
            if (i >= arrayListArr[2].size()) {
                return false;
            }
            dsb dsbVar2 = (dsb) arrayListArr[2].get(i);
            if (dsbVar2.id == dsbVar.id && dsbVar2.dc_id == dsbVar.dc_id) {
                return true;
            }
            i++;
        }
    }

    public final void D1(long j, long j3, ysb ysbVar) {
        pxb pxbVar;
        if (ysbVar != null && (pxbVar = ysbVar.ai_style) != null) {
            H1(j, pxbVar);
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

    public final void E1(e eVar, boolean z, int i, lpd lpdVar) {
        int size = lpdVar.sets.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.N.l(lpdVar.sets.get(i3).set.id);
        }
        G0(i, false);
        getNotificationCenter().k(jq7.a1, lpdVar.sets);
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        e eVar2 = z ? eVar : null;
        ArrayList<vzc> arrayList = lpdVar.sets;
        j2b j2bVar = new j2b(parentActivity);
        vzc vzcVar = arrayList.get(0);
        boolean z2 = vzcVar.set.masks;
        bf bfVar = j2bVar.a;
        if (z2) {
            j2bVar.d = true;
            bfVar.V = md6.M0(2131754084, null);
        } else {
            j2bVar.d = false;
            bfVar.V = md6.M0(2131754079, null);
        }
        j2bVar.c = new ArrayList(arrayList);
        j2bVar.e = eVar2;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        j2bVar.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        fwe.X(textView, eve.A6, null);
        textView.setGravity(f2i.y());
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pm.M(23.0f), pm.M(10.0f), pm.M(23.0f), 0);
        if (vzcVar.set.masks) {
            textView.setText(md6.M0(2131754085, null));
        } else {
            textView.setText(md6.M0(2131754080, null));
        }
        linearLayout.addView(textView, f2i.o(-2, -2));
        a89 a89Var = new a89(parentActivity, null);
        bfVar.getContext();
        a89Var.setLayoutManager(new h66(1, false));
        a89Var.setAdapter(new aaa(j2bVar, parentActivity, (byte) 3));
        a89Var.setVerticalScrollBarEnabled(false);
        a89Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        a89Var.setGlowColor(-657673);
        linearLayout.addView(a89Var, f2i.k(0.0f, 10.0f, 0.0f, 0.0f, -1, -2));
        j2bVar.g(md6.M0(2131751964, null), new d7a((byte) 23));
        if (eVar2 != null) {
            j2bVar.j(md6.M0(2131745018, null), new mr9(j2bVar, (byte) 27));
        }
        eVar.showDialog(bfVar);
    }

    public final void F() {
        byte b = 0;
        if (getUserConfig().g0 != null) {
            String str = getUserConfig().g0;
            jpd r0 = r0(str);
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
        lce lceVar = new lce();
        lceVar.stickerset = new n5c();
        getConnectionsManager().sendRequest(lceVar, new qq6(this, b));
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
        w8d w8dVar;
        int i;
        jlb jlbVar;
        String str2;
        TLRPC.FileLocation fileLocation;
        Intent intent;
        String str3;
        Bitmap bitmap;
        Bitmap bitmap2;
        StringBuilder sb;
        jlb O0;
        char c;
        StringBuilder sb2;
        cob cobVar;
        u9d u9dVar;
        ut6 ut6Var = this;
        ArrayList arrayList2 = arrayList;
        try {
            if (yda.o == null) {
                yda.o = UUID.randomUUID().toString();
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("directShareHash2", yda.o).commit();
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            String str4 = "compose";
            jlb jlbVar2 = null;
            if (z) {
                StringBuilder sb3 = new StringBuilder();
                HashSet hashSet = new HashSet();
                sb3.append(ut6Var.currentAccount);
                char c3 = ';';
                sb3.append(';');
                sb3.append(yda.s0);
                sb3.append(';');
                sb3.append(yda.o);
                sb3.append(';');
                sb3.append(md6.M0(2131747876, null));
                hashSet.add("compose");
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    String str5 = str4;
                    long G1 = n57.G1(((z1d) arrayList2.get(i3)).peer);
                    w8d b22 = pth.D(G1) ? ut6Var.getMessagesController().b2(Long.valueOf(G1)) : null;
                    if (pth.D(G1)) {
                        sb = sb3;
                        O0 = null;
                    } else {
                        sb = sb3;
                        O0 = ut6Var.getMessagesController().O0(Long.valueOf(-G1));
                    }
                    if ((b22 == null || hif.z(b22)) && O0 == null) {
                        c = c3;
                        sb2 = sb;
                    } else {
                        TLRPC.FileLocation fileLocation2 = (b22 == null || (u9dVar = b22.photo) == null) ? (O0 == null || (cobVar = O0.photo) == null) ? null : cobVar.photo_small : u9dVar.photo_small;
                        sb2 = sb;
                        sb2.append(c3);
                        sb2.append(G1);
                        sb2.append(c3);
                        sb2.append(b22 != null ? wu2.m(0, b22.first_name, b22.last_name) : O0.title);
                        if (fileLocation2 != null) {
                            ut6Var.getFileLoader().getClass();
                            File M = sc4.M(fileLocation2, null, true, true);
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
                    for (aia aiaVar : fia.f(a.b)) {
                        if (!aiaVar.b.startsWith("ndid_")) {
                            hashSet2.add(aiaVar.b);
                        }
                    }
                    if (hashSet2.equals(hashSet)) {
                        return;
                    }
                }
                sharedPreferences.edit().putString("shortcutsContentHash", a).apply();
                fia.o(a.b);
                str = str6;
            } else {
                List f = fia.f(a.b);
                if (f == null || f.isEmpty()) {
                    str = "compose";
                } else {
                    str = "compose";
                    arrayList4.add(str);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        arrayList4.add("did3_" + n57.G1(((z1d) arrayList2.get(i4)).peer));
                    }
                    for (int i5 = 0; i5 < f.size(); i5++) {
                        String str7 = ((aia) f.get(i5)).b;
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
                    fia.p(a.b, arrayList5);
                }
            }
            Intent intent2 = new Intent(a.b, (Class<?>) LaunchActivity.class);
            intent2.setAction("new_dialog");
            ArrayList arrayList6 = new ArrayList();
            Context context = a.b;
            aia aiaVar2 = new aia();
            aiaVar2.a = context;
            aiaVar2.b = str;
            aiaVar2.e = md6.M0(2131747876, null);
            aiaVar2.f = md6.M0(2131747876, null);
            aiaVar2.h = IconCompat.d(a.b, R.drawable.shortcut_compose);
            aiaVar2.m = 0;
            aiaVar2.c = new Intent[]{intent2};
            if (TextUtils.isEmpty(aiaVar2.e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = aiaVar2.c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (z) {
                fia.n(a.b, aiaVar2);
            } else {
                arrayList6.add(aiaVar2);
                if (arrayList3.contains(str)) {
                    fia.A(a.b, arrayList6);
                } else {
                    fia.a(a.b, arrayList6);
                }
                arrayList6.clear();
            }
            HashSet hashSet3 = new HashSet(1);
            hashSet3.add(b2);
            int i6 = 0;
            while (i6 < arrayList2.size()) {
                Intent intent3 = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
                long G12 = n57.G1(((z1d) arrayList2.get(i6)).peer);
                if (pth.D(G12)) {
                    intent3.putExtra("userId", G12);
                    w8dVar = ut6Var.getMessagesController().b2(Long.valueOf(G12));
                } else {
                    long j = -G12;
                    jlb O02 = ut6Var.getMessagesController().O0(Long.valueOf(j));
                    intent3.putExtra("chatId", j);
                    jlbVar2 = O02;
                    w8dVar = null;
                }
                if ((w8dVar == null || hif.z(w8dVar)) && jlbVar2 == null) {
                    i = i6;
                    jlbVar = null;
                } else if (w8dVar != null) {
                    str2 = wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                    u9d u9dVar2 = w8dVar.photo;
                    if (u9dVar2 != null) {
                        fileLocation = u9dVar2.photo_small;
                        intent3.putExtra("currentAccount", ut6Var.currentAccount);
                        intent3.setAction("com.tmessages.openchat" + G12);
                        intent3.putExtra("dialogId", G12);
                        intent3.putExtra("hash", yda.o);
                        intent3.addFlags(67108864);
                        if (fileLocation == null) {
                            try {
                                try {
                                    ut6Var.getFileLoader().getClass();
                                    try {
                                        bitmap = BitmapFactory.decodeFile(sc4.M(fileLocation, null, true, true).toString());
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
                                                            jlbVar = null;
                                                            xc4.g(th, true);
                                                            bitmap2 = bitmap;
                                                            String str8 = "did3_" + G12;
                                                            if (!TextUtils.isEmpty(str3)) {
                                                            }
                                                            Context context2 = a.b;
                                                            aia aiaVar3 = new aia();
                                                            aiaVar3.a = context2;
                                                            aiaVar3.b = str8;
                                                            aiaVar3.e = r12;
                                                            aiaVar3.f = r12;
                                                            aiaVar3.m = i + 1;
                                                            aiaVar3.c = new Intent[]{intent};
                                                            if (yda.s0) {
                                                            }
                                                            if (bitmap2 == null) {
                                                            }
                                                            if (!z) {
                                                            }
                                                            ut6Var = this;
                                                            arrayList2 = arrayList;
                                                            i6 = i + 1;
                                                            jlbVar2 = jlbVar;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        str3 = str2;
                                                        i = i6;
                                                        jlbVar = null;
                                                        xc4.g(th, true);
                                                        bitmap2 = bitmap;
                                                        String str82 = "did3_" + G12;
                                                        if (!TextUtils.isEmpty(str3)) {
                                                        }
                                                        Context context22 = a.b;
                                                        aia aiaVar32 = new aia();
                                                        aiaVar32.a = context22;
                                                        aiaVar32.b = str82;
                                                        aiaVar32.e = r12;
                                                        aiaVar32.f = r12;
                                                        aiaVar32.m = i + 1;
                                                        aiaVar32.c = new Intent[]{intent};
                                                        if (yda.s0) {
                                                        }
                                                        if (bitmap2 == null) {
                                                        }
                                                        if (!z) {
                                                        }
                                                        ut6Var = this;
                                                        arrayList2 = arrayList;
                                                        i6 = i + 1;
                                                        jlbVar2 = jlbVar;
                                                    }
                                                } else {
                                                    intent = intent3;
                                                    str3 = str2;
                                                    i = i6;
                                                }
                                                g2.set(pm.M(2.0f), pm.M(2.0f), pm.M(46.0f), pm.M(46.0f));
                                                jlbVar = null;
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
                                                    xc4.g(th, true);
                                                    bitmap2 = bitmap;
                                                    String str822 = "did3_" + G12;
                                                    if (!TextUtils.isEmpty(str3)) {
                                                    }
                                                    Context context222 = a.b;
                                                    aia aiaVar322 = new aia();
                                                    aiaVar322.a = context222;
                                                    aiaVar322.b = str822;
                                                    aiaVar322.e = r12;
                                                    aiaVar322.f = r12;
                                                    aiaVar322.m = i + 1;
                                                    aiaVar322.c = new Intent[]{intent};
                                                    if (yda.s0) {
                                                    }
                                                    if (bitmap2 == null) {
                                                    }
                                                    if (!z) {
                                                    }
                                                    ut6Var = this;
                                                    arrayList2 = arrayList;
                                                    i6 = i + 1;
                                                    jlbVar2 = jlbVar;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                intent = intent3;
                                            }
                                        } else {
                                            intent = intent3;
                                            str3 = str2;
                                            i = i6;
                                            jlbVar = null;
                                            bitmap2 = bitmap;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        intent = intent3;
                                        jlbVar = null;
                                        str3 = str2;
                                        i = i6;
                                        bitmap = jlbVar;
                                        xc4.g(th, true);
                                        bitmap2 = bitmap;
                                        String str8222 = "did3_" + G12;
                                        if (!TextUtils.isEmpty(str3)) {
                                        }
                                        Context context2222 = a.b;
                                        aia aiaVar3222 = new aia();
                                        aiaVar3222.a = context2222;
                                        aiaVar3222.b = str8222;
                                        aiaVar3222.e = r12;
                                        aiaVar3222.f = r12;
                                        aiaVar3222.m = i + 1;
                                        aiaVar3222.c = new Intent[]{intent};
                                        if (yda.s0) {
                                        }
                                        if (bitmap2 == null) {
                                        }
                                        if (!z) {
                                        }
                                        ut6Var = this;
                                        arrayList2 = arrayList;
                                        i6 = i + 1;
                                        jlbVar2 = jlbVar;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    intent = intent3;
                                    jlbVar = null;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                intent = intent3;
                                str3 = str2;
                                i = i6;
                                jlbVar = null;
                            }
                        } else {
                            intent = intent3;
                            str3 = str2;
                            i = i6;
                            jlbVar = null;
                            bitmap2 = null;
                        }
                        String str82222 = "did3_" + G12;
                        String str9 = !TextUtils.isEmpty(str3) ? " " : str3;
                        Context context22222 = a.b;
                        aia aiaVar32222 = new aia();
                        aiaVar32222.a = context22222;
                        aiaVar32222.b = str82222;
                        aiaVar32222.e = str9;
                        aiaVar32222.f = str9;
                        aiaVar32222.m = i + 1;
                        aiaVar32222.c = new Intent[]{intent};
                        if (yda.s0) {
                            eu euVar = new eu(0);
                            euVar.addAll(hashSet3);
                            aiaVar32222.j = euVar;
                        }
                        if (bitmap2 == null) {
                            aiaVar32222.h = IconCompat.c(bitmap2);
                        } else {
                            aiaVar32222.h = IconCompat.d(a.b, R.drawable.shortcut_user);
                        }
                        if (!z) {
                            Context context3 = a.b;
                            if (TextUtils.isEmpty(aiaVar32222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr2 = aiaVar32222.c;
                            if (intentArr2 == null || intentArr2.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            fia.n(context3, aiaVar32222);
                        } else {
                            if (TextUtils.isEmpty(aiaVar32222.e)) {
                                throw new IllegalArgumentException("Shortcut must have a non-empty label");
                            }
                            Intent[] intentArr3 = aiaVar32222.c;
                            if (intentArr3 == null || intentArr3.length == 0) {
                                throw new IllegalArgumentException("Shortcut must have an intent");
                            }
                            arrayList6.add(aiaVar32222);
                            if (arrayList3.contains(str82222)) {
                                fia.A(a.b, arrayList6);
                            } else {
                                fia.a(a.b, arrayList6);
                            }
                            arrayList6.clear();
                        }
                    }
                    fileLocation = null;
                    intent3.putExtra("currentAccount", ut6Var.currentAccount);
                    intent3.setAction("com.tmessages.openchat" + G12);
                    intent3.putExtra("dialogId", G12);
                    intent3.putExtra("hash", yda.o);
                    intent3.addFlags(67108864);
                    if (fileLocation == null) {
                    }
                    String str822222 = "did3_" + G12;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                    Context context222222 = a.b;
                    aia aiaVar322222 = new aia();
                    aiaVar322222.a = context222222;
                    aiaVar322222.b = str822222;
                    aiaVar322222.e = str9;
                    aiaVar322222.f = str9;
                    aiaVar322222.m = i + 1;
                    aiaVar322222.c = new Intent[]{intent};
                    if (yda.s0) {
                    }
                    if (bitmap2 == null) {
                    }
                    if (!z) {
                    }
                } else {
                    String str10 = jlbVar2.title;
                    cob cobVar2 = jlbVar2.photo;
                    if (cobVar2 != null) {
                        TLRPC.FileLocation fileLocation3 = cobVar2.photo_small;
                        str2 = str10;
                        fileLocation = fileLocation3;
                        intent3.putExtra("currentAccount", ut6Var.currentAccount);
                        intent3.setAction("com.tmessages.openchat" + G12);
                        intent3.putExtra("dialogId", G12);
                        intent3.putExtra("hash", yda.o);
                        intent3.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str8222222 = "did3_" + G12;
                        if (!TextUtils.isEmpty(str3)) {
                        }
                        Context context2222222 = a.b;
                        aia aiaVar3222222 = new aia();
                        aiaVar3222222.a = context2222222;
                        aiaVar3222222.b = str8222222;
                        aiaVar3222222.e = str9;
                        aiaVar3222222.f = str9;
                        aiaVar3222222.m = i + 1;
                        aiaVar3222222.c = new Intent[]{intent};
                        if (yda.s0) {
                        }
                        if (bitmap2 == null) {
                        }
                        if (!z) {
                        }
                    } else {
                        str2 = str10;
                        fileLocation = null;
                        intent3.putExtra("currentAccount", ut6Var.currentAccount);
                        intent3.setAction("com.tmessages.openchat" + G12);
                        intent3.putExtra("dialogId", G12);
                        intent3.putExtra("hash", yda.o);
                        intent3.addFlags(67108864);
                        if (fileLocation == null) {
                        }
                        String str82222222 = "did3_" + G12;
                        if (!TextUtils.isEmpty(str3)) {
                        }
                        Context context22222222 = a.b;
                        aia aiaVar32222222 = new aia();
                        aiaVar32222222.a = context22222222;
                        aiaVar32222222.b = str82222222;
                        aiaVar32222222.e = str9;
                        aiaVar32222222.f = str9;
                        aiaVar32222222.m = i + 1;
                        aiaVar32222222.c = new Intent[]{intent};
                        if (yda.s0) {
                        }
                        if (bitmap2 == null) {
                        }
                        if (!z) {
                        }
                    }
                }
                ut6Var = this;
                arrayList2 = arrayList;
                i6 = i + 1;
                jlbVar2 = jlbVar;
            }
        } catch (Throwable unused2) {
        }
    }

    public final void F1(long j, long j3, pt6 pt6Var) {
        SharedPreferences l = op1.l(new StringBuilder("2voicedrafts_"), this.currentAccount, a.b, 0);
        long hash = Objects.hash(Long.valueOf(j), Long.valueOf(j3));
        String str = hash + "";
        if (pt6Var == null) {
            l.edit().remove(str).apply();
            this.U1.l(hash);
        } else {
            l.edit().putString(str, pt6Var.toString()).apply();
            this.U1.k(hash, pt6Var);
        }
    }

    public final void G(long j, long j3, boolean z) {
        xj6 xj6Var = this.x1;
        xj6 xj6Var2 = (xj6) xj6Var.f(j);
        ysb ysbVar = xj6Var2 != null ? (ysb) xj6Var2.f(j3) : null;
        if (ysbVar != null) {
            if (z) {
                v3c v3cVar = ysbVar.reply_to;
                if (v3cVar != null) {
                    if (v3cVar.reply_to_msg_id == 0) {
                        return;
                    } else {
                        v3cVar.reply_to_msg_id = 0;
                    }
                }
                ysbVar.flags &= -2;
                W1(j, j3, ysbVar.message, ysbVar.entities, null, null, null, 0L, ysbVar.no_webpage, true, null);
                return;
            }
            xj6 xj6Var3 = (xj6) xj6Var.f(j);
            if (xj6Var3 != null) {
                xj6Var3.l(j3);
                if (xj6Var3.m() == 0) {
                    xj6Var.l(j);
                }
            }
            xj6 xj6Var4 = this.y1;
            xj6 xj6Var5 = (xj6) xj6Var4.f(j);
            if (xj6Var5 != null) {
                xj6Var5.l(j3);
                if (xj6Var5.m() == 0) {
                    xj6Var4.l(j);
                }
            }
            SharedPreferences sharedPreferences = this.z1;
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
                getMessagesController().m5(null);
                getNotificationCenter().k(jq7.r, new Object[0]);
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder o = qm8.o(j, "t_", "_");
            o.append(j3);
            SharedPreferences.Editor remove = edit.remove(o.toString());
            StringBuilder o2 = qm8.o(j, "rt_", "_");
            o2.append(j3);
            remove.remove(o2.toString()).commit();
        }
    }

    public final void G0(int i, boolean z) {
        if (!z) {
            l9e l9eVar = new l9e();
            l9eVar.limit = 0;
            l9eVar.masks = i == 1;
            l9eVar.emojis = i == 5;
            getConnectionsManager().sendRequest(l9eVar, new s12(this, i, (byte) 2));
            return;
        }
        int i3 = rd7.w1(this.currentAccount).c4.getInt("archivedStickersCount" + i, -1);
        if (i3 == -1) {
            G0(i, false);
        } else {
            this.f0[i] = i3;
            getNotificationCenter().k(jq7.b1, Integer.valueOf(i));
        }
    }

    public final void G1(ytb ytbVar) {
        ArrayList<xtb>[] arrayListArr = this.I0;
        int i = 0;
        if (arrayListArr[0] != null) {
            long j = ytbVar.document_id;
            int i3 = 0;
            while (i3 < arrayListArr[0].size()) {
                if ((arrayListArr[0].get(i3) instanceof ytb) && ((ytb) arrayListArr[0].get(i3)).document_id == j) {
                    arrayListArr[0].remove(i3);
                    i3--;
                }
                i3++;
            }
            arrayListArr[0].add(0, ytbVar);
            while (arrayListArr[0].size() > 50) {
                vd4.w(1, arrayListArr[0]);
            }
            jed jedVar = new jed();
            jedVar.hash = this.H0[0];
            jedVar.statuses = arrayListArr[0];
            getMessagesStorage().a.b(new oc4((Object) this, i, (Object) jedVar, (byte) 6));
        }
    }

    public final void H(boolean z) {
        this.x1.b();
        this.y1.b();
        this.w1.b();
        this.z1.edit().clear().commit();
        if (z) {
            getMessagesController().m5(null);
            getNotificationCenter().k(jq7.r, new Object[0]);
        }
    }

    public final void H0() {
        I0(false, true, null);
    }

    public final void H1(long j, pxb pxbVar) {
        l();
        if (B0(pxbVar)) {
            pxbVar = null;
        }
        xj6 xj6Var = this.u1;
        if (k((pxb) xj6Var.f(j), pxbVar)) {
            return;
        }
        SharedPreferences.Editor edit = l().edit();
        if (pxbVar == null) {
            xj6Var.l(j);
            edit.remove(String.valueOf(j));
        } else {
            xj6Var.k(j, pxbVar);
            try {
                SerializedData serializedData = new SerializedData(pxbVar.getObjectSize());
                pxbVar.serializeToStream(serializedData);
                edit.putString(String.valueOf(j), Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        edit.apply();
        getNotificationCenter().k(jq7.d6, Long.valueOf(j));
    }

    public final void I() {
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.p1.clear();
        getNotificationCenter().k(jq7.U0, new Object[0]);
        getNotificationCenter().k(jq7.V0, new Object[0]);
        getNotificationCenter().k(jq7.W0, new Object[0]);
        getNotificationCenter().k(jq7.X0, new Object[0]);
        getMessagesStorage().a.b(new kt6(this, (byte) 17));
        p();
    }

    public final void I0(boolean z, boolean z2, xy4 xy4Var) {
        this.c = true;
        if (z) {
            getMessagesStorage().a.b(new kt6(this, (byte) 16));
            return;
        }
        n9e n9eVar = new n9e();
        n9eVar.hash = z2 ? 0L : this.a;
        getConnectionsManager().sendRequest(n9eVar, new fx3(this, xy4Var, (byte) 28));
    }

    public final void I1(long j, igb igbVar) {
        if (igbVar == null) {
            return;
        }
        this.B1.put(igbVar.user_id + "_" + j, igbVar);
        getMessagesStorage().a.b(new vd6((Object) this, (Object) igbVar, j, (byte) 1));
    }

    public final boolean J(long j) {
        for (int i = 0; i < this.m1.size(); i++) {
            if (pth.n(((z1d) this.m1.get(i)).peer) == j) {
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
        vtb vtbVar;
        Throwable th;
        SharedPreferences l = op1.l(new StringBuilder("avatar_constructor"), this.currentAccount, a.b, 0);
        vtb vtbVar2 = null;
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
                vtbVar = (vtb) utb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    if (z) {
                        this.P1 = vtbVar;
                    } else {
                        this.Q1 = vtbVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    xc4.g(th, true);
                    vtbVar2 = vtbVar;
                    if (vtbVar2 == null) {
                    }
                    uwd uwdVar = new uwd();
                    if (vtbVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(uwdVar, new oj1((Object) this, (Object) l, z, (byte) 7));
                }
            } catch (Throwable th3) {
                vtbVar = null;
                th = th3;
            }
            vtbVar2 = vtbVar;
        }
        if (vtbVar2 == null && System.currentTimeMillis() - j <= 86400000) {
            boolean z2 = i21.a;
            return;
        }
        uwd uwdVar2 = new uwd();
        if (vtbVar2 != null) {
            uwdVar2.hash = vtbVar2.hash;
        }
        getConnectionsManager().sendRequest(uwdVar2, new oj1((Object) this, (Object) l, z, (byte) 7));
    }

    public final void J1(gg7 gg7Var, a9c a9cVar) {
        SQLiteCursor queryFinalized;
        if (gg7Var != null) {
            try {
                if (gg7Var.b != 0) {
                    SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM bot_keyboard_topics WHERE uid = " + gg7Var.a + " AND tid = " + gg7Var.b, new Object[0]);
                } else {
                    SQLiteDatabase sQLiteDatabase2 = getMessagesStorage().b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM bot_keyboard WHERE uid = " + gg7Var.a, new Object[0]);
                }
                int intValue = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                queryFinalized.dispose();
                if (intValue < a9cVar.id || n57.t3(intValue) || n57.t3(a9cVar.id)) {
                    SQLitePreparedStatement executeFast = gg7Var.b != 0 ? getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard_topics VALUES(?, ?, ?, ?)") : getMessagesStorage().b.executeFast("REPLACE INTO bot_keyboard VALUES(?, ?, ?)");
                    executeFast.requery();
                    n57.G5(a9cVar);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(a9cVar.getObjectSize());
                    a9cVar.serializeToStream(nativeByteBuffer);
                    long j = gg7Var.b;
                    long j3 = gg7Var.a;
                    if (j != 0) {
                        executeFast.bindLong(1, j3);
                        executeFast.bindLong(2, gg7Var.b);
                        executeFast.bindInteger(3, a9cVar.id);
                        executeFast.bindByteBuffer(4, nativeByteBuffer);
                    } else {
                        executeFast.bindLong(1, j3);
                        executeFast.bindInteger(2, a9cVar.id);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                    }
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    pm.h3(new ir6(this, gg7Var, a9cVar));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public final Intent K(long j) {
        if (j == 0) {
            return null;
        }
        Intent intent = new Intent(a.b, (Class<?>) OpenAttachedMenuBotReceiver.class);
        if (!pth.D(j)) {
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

    public final void K0(long j, long j3, boolean z, int i, q97 q97Var) {
        if (z) {
            igb igbVar = (igb) this.B1.get(j + "_" + j3);
            if (igbVar != null) {
                getNotificationCenter().k(jq7.F0, igbVar, Integer.valueOf(i));
                return;
            }
        }
        getMessagesStorage().a.b(new y80((ih0) this, j, j3, (Object) q97Var, i, (byte) 3));
    }

    public final void K1(String str, jpd jpdVar, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getMessagesStorage().a.b(new g56((Object) this, (Object) jpdVar, (Object) str, i, (byte) 3));
    }

    public final Intent L(long j) {
        Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
        if (pth.B(j)) {
            int i = (int) (4294967295L & j);
            intent.putExtra("encId", i);
            if (getMessagesController().c1(Integer.valueOf(i)) == null) {
                return null;
            }
        } else if (pth.D(j)) {
            intent.putExtra("userId", j);
        } else {
            if (!pth.y(j)) {
                return null;
            }
            intent.putExtra("chatId", -j);
        }
        intent.putExtra("currentAccount", this.currentAccount);
        intent.setAction("com.tmessages.openchat" + j);
        intent.addFlags(67108864);
        return intent;
    }

    public final igb L0(long j, long j3) {
        igb igbVar;
        NativeByteBuffer byteBufferValue;
        SQLiteDatabase sQLiteDatabase = getMessagesStorage().b;
        Locale locale = Locale.US;
        StringBuilder o = qm8.o(j, "SELECT info FROM bot_info_v2 WHERE uid = ", " AND dialogId = ");
        o.append(j3);
        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
        if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
            igbVar = null;
        } else {
            igbVar = igb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
            byteBufferValue.reuse();
        }
        queryFinalized.dispose();
        return igbVar;
    }

    public final void L1(final boolean z, ArrayList arrayList, final ArrayList arrayList2, final int i, final long j, final boolean z2) {
        final ArrayList arrayList3 = arrayList != null ? new ArrayList(arrayList) : null;
        getMessagesStorage().a.b(new Runnable() { // from class: xr6
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList4 = arrayList2;
                long j3 = j;
                boolean z3 = z2;
                ut6 ut6Var = ut6.this;
                ArrayList arrayList5 = arrayList3;
                boolean z4 = z;
                int i3 = i;
                try {
                    if (arrayList5 == null) {
                        SQLitePreparedStatement executeFast = ut6Var.getMessagesStorage().b.executeFast("UPDATE stickers_featured SET date = ? WHERE id = ? AND emoji = ?");
                        executeFast.requery();
                        executeFast.bindInteger(1, i3);
                        executeFast.bindInteger(2, z4 ? 2 : 1);
                        executeFast.bindInteger(3, z4 ? 1 : 0);
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_featured VALUES(?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    int i4 = 4;
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        i4 += ((vzc) arrayList5.get(i5)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i4);
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer((arrayList4.size() << 3) + 4);
                    nativeByteBuffer.writeInt32(arrayList5.size());
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        ((vzc) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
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
                    xc4.g(e, true);
                }
            }
        });
    }

    public final void M0(gg7 gg7Var, boolean z) {
        a9c a9cVar = (a9c) this.D1.get(gg7Var);
        byte b = 1;
        if (a9cVar != null) {
            getNotificationCenter().k(jq7.I0, a9cVar, gg7Var);
        } else {
            getMessagesStorage().a.b(new pq6(this, gg7Var, z, b));
        }
    }

    public final void M1(int i, int i3, long j, long j3) {
        getMessagesStorage().a.b(new m97(this, j3, j, i, i3, (byte) 2));
    }

    public final void N0() {
        if (getUserConfig().w || this.A1) {
            return;
        }
        this.A1 = true;
        getConnectionsManager().sendRequest(new j9e((byte) 0), new qq6(this, (byte) 2));
    }

    public final void N1(jpd jpdVar, boolean z) {
        uzc uzcVar;
        uzc uzcVar2;
        if (jpdVar == null || (uzcVar = jpdVar.set) == null) {
            return;
        }
        this.M.k(uzcVar.id, jpdVar);
        if (!TextUtils.isEmpty(jpdVar.set.short_name)) {
            this.R.put(jpdVar.set.short_name.toLowerCase(), jpdVar);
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
                    jpd jpdVar2 = (jpd) arrayList.get(i3);
                    if (jpdVar2 != null && (uzcVar2 = jpdVar2.set) != null && uzcVar2.id == jpdVar.set.id) {
                        arrayList.set(i3, jpdVar);
                    }
                }
            }
            i++;
        }
        long j = jpdVar.set.id;
        xj6 xj6Var = this.Q;
        if (xj6Var.d(j)) {
            xj6Var.k(jpdVar.set.id, jpdVar);
        }
        Z1(jpdVar);
        uzc uzcVar3 = jpdVar.set;
        int i4 = uzcVar3.masks ? 1 : uzcVar3.emojis ? 5 : 0;
        if (z) {
            getNotificationCenter().k(jq7.z0, Integer.valueOf(i4), Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i, boolean z) {
        owd owdVar;
        boolean[] zArr = this.L0;
        if (zArr[i]) {
            return;
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new vv1(this, i, (byte) 4));
            return;
        }
        long[] jArr = this.H0;
        if (i == 0) {
            bxd bxdVar = new bxd();
            bxdVar.hash = jArr[i];
            owdVar = bxdVar;
        } else if (i == 1) {
            twd twdVar = new twd();
            twdVar.hash = jArr[i];
            owdVar = twdVar;
        } else {
            owd owdVar2 = new owd();
            owdVar2.hash = jArr[i];
            owdVar = owdVar2;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(owdVar, new ts6(this, i, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(boolean z, boolean z2) {
        rae raeVar;
        long j;
        boolean[] zArr = this.A0;
        if (zArr[z ? 1 : 0]) {
            return;
        }
        zArr[z ? 1 : 0] = true;
        byte b = 0;
        if (z2) {
            getMessagesStorage().a.b(new vq6(this, z, b));
            return;
        }
        long[] jArr = this.t0;
        if (z) {
            qae qaeVar = new qae();
            long j3 = jArr[1];
            qaeVar.hash = j3;
            j = j3;
            raeVar = qaeVar;
        } else {
            rae raeVar2 = new rae();
            long j4 = jArr[0];
            raeVar2.hash = j4;
            raeVar = raeVar2;
            j = j4;
        }
        getConnectionsManager().sendRequest(raeVar, new zq6(this, z, j, (byte) 0));
    }

    public final void O1(int i, int i3, long j, ArrayList arrayList) {
        getMessagesStorage().a.b(new z96(this, arrayList != null ? new ArrayList(arrayList) : null, i, i3, j));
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
                getMessagesStorage().a.b(new mr6(this, str, b));
            }
        }
    }

    public final void P0(uzc uzcVar, boolean z) {
        if (z) {
            getMessagesStorage().a.b(new hh6((Object) this, (Object) uzcVar, (byte) 24));
            return;
        }
        lce lceVar = new lce();
        k5c k5cVar = new k5c();
        lceVar.stickerset = k5cVar;
        k5cVar.id = uzcVar.id;
        k5cVar.access_hash = uzcVar.access_hash;
        getConnectionsManager().sendRequest(lceVar, new qq6(this, (byte) 8));
    }

    public final void Q(a5c a5cVar, qjf qjfVar) {
        String z0 = z0(a5cVar);
        HashMap hashMap = this.O0;
        ArrayList arrayList = (ArrayList) hashMap.get(z0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(z0, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList.add(qjfVar);
            return;
        }
        arrayList.add(qjfVar);
        lce lceVar = new lce();
        lceVar.stickerset = a5cVar;
        getConnectionsManager().sendRequest(lceVar, new lr6(this, z0, (byte) 1));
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
            getMessagesStorage().a.b(new kt6(this, (byte) 14));
            this.q1 = true;
            return;
        }
        this.r1 = true;
        l5e l5eVar = new l5e();
        l5eVar.hash = 0L;
        l5eVar.bots_pm = false;
        l5eVar.correspondents = true;
        l5eVar.groups = false;
        l5eVar.channels = false;
        l5eVar.bots_inline = true;
        l5eVar.bots_guestchat = true;
        l5eVar.bots_app = true;
        l5eVar.offset = 0;
        l5eVar.limit = 20;
        getConnectionsManager().sendRequestTyped(l5eVar, new mc((byte) 0), new zu4((Object) this, (byte) 17));
    }

    public final void Q1(long j) {
        ArrayList arrayList = this.n1;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((z1d) arrayList.get(i)).peer.user_id == j) {
                arrayList.remove(i);
                q5e q5eVar = new q5e();
                q5eVar.category = a2d.c;
                q5eVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(q5eVar, new gf1((byte) 2));
                getMessagesStorage().a.b(new os6(this, j, 1));
                getNotificationCenter().k(jq7.V0, new Object[0]);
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
        ns6 ns6Var = new ns6(this, num, arrayList, z2, z, arrayListArr, runnable);
        ArrayList arrayList2 = arrayListArr[0];
        if ((arrayList2 != null && !arrayList2.isEmpty()) || this.H1) {
            ns6Var.run();
            return;
        }
        this.H1 = true;
        boolean[] zArr = new boolean[1];
        pm.h3(new x95((Object) this, (Object) zArr, (Object) arrayListArr, (Object) ns6Var, (byte) 27));
        pm.i3(new hh6((Object) zArr, (Object) ns6Var, (byte) 23), 900L);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0165 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(final long j, final int i, final int i3, final int i4, final int i5, final long j3, int i6, final int i7, final int i8, a69 a69Var, String str) {
        final boolean z;
        ree reeVar;
        if (pth.y(j)) {
            if (lc2.S(this.currentAccount, -j)) {
                z = true;
                if (i21.a) {
                    xc4.b("load media did " + j + " count = " + i + " max_id " + i3 + " type = " + i5 + " cache = " + i6 + " classGuid = " + i7);
                }
                if ((i6 == 0 && TextUtils.isEmpty(str)) || pth.B(j)) {
                    ot6 ot6Var = new ot6(this, i, j, i4, j3, i5, a69Var, i3, i7, i6, z, i8);
                    hg7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(ot6Var);
                    SparseArray sparseArray = messagesStorage.h;
                    ArrayList arrayList = (ArrayList) sparseArray.get(i7);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray.put(i7, arrayList);
                    }
                    arrayList.add(ot6Var);
                    return;
                }
                reeVar = new ree();
                reeVar.limit = i;
                if (i4 == 0) {
                    reeVar.offset_id = i4;
                    reeVar.add_offset = -i;
                } else {
                    reeVar.offset_id = i3;
                }
                if (a69Var != null) {
                    reeVar.saved_reaction.add(a69Var.g());
                }
                if (i5 != 0) {
                    reeVar.filter = new ohc();
                } else if (i5 == 6) {
                    reeVar.filter = new phc();
                } else if (i5 == 7) {
                    reeVar.filter = new thc();
                } else if (i5 == 1) {
                    reeVar.filter = new khc();
                } else if (i5 == 2) {
                    reeVar.filter = new rhc();
                } else if (i5 == 3) {
                    reeVar.filter = new shc();
                } else if (i5 == 4) {
                    reeVar.filter = new mhc();
                } else if (i5 == 5) {
                    reeVar.filter = new lhc();
                } else if (i5 == 8) {
                    reeVar.filter = new qhc();
                }
                if (TextUtils.isEmpty(str)) {
                    reeVar.q = str;
                } else {
                    reeVar.q = "";
                }
                reeVar.peer = getMessagesController().n1(j);
                if (j3 != 0) {
                    if (j == getUserConfig().e()) {
                        reeVar.saved_peer_id = getMessagesController().n1(j3);
                    } else {
                        reeVar.top_msg_id = (int) j3;
                        reeVar.flags |= 2;
                    }
                }
                if (reeVar.peer != null) {
                    return;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(reeVar, new RequestDelegate(j, i4, i, i3, i5, j3, i7, z, i8) { // from class: et6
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
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        if (bvbVar == null) {
                            und undVar = (und) tLObject;
                            ut6 ut6Var = ut6.this;
                            rd7 messagesController = ut6Var.getMessagesController();
                            ArrayList<a9c> arrayList2 = undVar.messages;
                            long j4 = this.b;
                            messagesController.u4(arrayList2, j4);
                            ArrayList<a9c> arrayList3 = undVar.messages;
                            int i9 = this.c;
                            boolean z2 = false;
                            if (i9 == 0 ? arrayList3.size() == 0 : arrayList3.size() <= 1) {
                                z2 = true;
                            }
                            ut6Var.x1(undVar, j4, this.d, this.e, i9, this.f, this.g, 0, this.h, z2, this.i);
                        }
                    }
                }), i7);
                return;
            }
        }
        z = false;
        if (i21.a) {
        }
        if (i6 == 0) {
        }
        reeVar = new ree();
        reeVar.limit = i;
        if (i4 == 0) {
        }
        if (a69Var != null) {
        }
        if (i5 != 0) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        reeVar.peer = getMessagesController().n1(j);
        if (j3 != 0) {
        }
        if (reeVar.peer != null) {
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
            if (i == ((n57) arrayList.get(i4)).j1()) {
                this.g1.add((n57) arrayList.remove(i4));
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
            if (i == ((n57) arrayList2.get(i5)).j1()) {
                arrayList2.remove(i5);
                i5--;
            }
            i5++;
        }
        while (i3 < this.e1.size()) {
            if (i == ((n57) this.e1.get(i3)).j1()) {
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
            if (((z1d) this.m1.get(i3)).peer.user_id == j) {
                this.m1.remove(i3);
                getNotificationCenter().k(jq7.U0, new Object[0]);
                q5e q5eVar = new q5e();
                q5eVar.category = a2d.f;
                q5eVar.peer = getMessagesController().n1(j);
                getMessagesStorage().a.b(new os6(this, j, i));
                getConnectionsManager().sendRequest(q5eVar, new gf1((byte) 2));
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
        String string = rd7.w1(this.currentAccount).e4.getString("reaction_on_double_tap", null);
        if (string == null || (this.r.get(string) == null && !string.startsWith("animated_"))) {
            return ((tfb) arrayList.get(0)).reaction;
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
                    a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r10), r10);
                    if (!(TLdeserialize.action instanceof vac)) {
                        pvd.b(TLdeserialize, byteBufferValue, j4);
                        TLdeserialize.id = queryFinalized.intValue(i3);
                        TLdeserialize.date = queryFinalized.intValue(2);
                        TLdeserialize.dialog_id = j;
                        hg7.d(TLdeserialize, arrayList8, arrayList9, null);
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
                        a9c TLdeserialize2 = a9c.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r11), r11);
                        if (!(TLdeserialize2.action instanceof vac)) {
                            pvd.b(TLdeserialize2, byteBufferValue2, j4);
                            TLdeserialize2.dialog_id = j;
                            hg7.d(TLdeserialize2, arrayList8, arrayList9, null);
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
                z2e z2eVar = new z2e();
                z2eVar.channel = getMessagesController().j1(j3);
                z2eVar.id = rd7.m1(arrayList4);
                arrayList2 = arrayList9;
                getConnectionsManager().sendRequest(z2eVar, new sq6(this, j3, j, arrayList4));
            } else {
                arrayList2 = arrayList9;
                ebe ebeVar = new ebe();
                ebeVar.id = rd7.m1(arrayList4);
                getConnectionsManager().sendRequest(ebeVar, new r97((Object) this, j, (Object) arrayList4, (byte) 4));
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
            xc4.g(e, true);
            return null;
        }
    }

    public final void T1(int i, ArrayList arrayList) {
        ArrayList[] arrayListArr = this.K;
        Collections.sort(arrayListArr[i], new hu4(arrayList, (byte) 1));
        this.b0[i] = t(arrayListArr[i]);
        getNotificationCenter().k(jq7.z0, Integer.valueOf(i), Boolean.FALSE);
    }

    public final ysb U(long j, long j3) {
        xj6 xj6Var = (xj6) this.x1.f(j);
        if (xj6Var == null) {
            return null;
        }
        return (ysb) xj6Var.f(j3);
    }

    public final void U0(final int i, final int i3, final long j) {
        xj6 xj6Var = this.t1;
        if (xj6Var.h(j) >= 0) {
            return;
        }
        xj6Var.k(j, Boolean.TRUE);
        final ree reeVar = new ree();
        reeVar.peer = getMessagesController().n1(j);
        reeVar.limit = 40;
        reeVar.offset_id = i;
        reeVar.q = "";
        reeVar.filter = new jhc((byte) 5);
        getConnectionsManager().sendRequest(reeVar, new RequestDelegate() { // from class: vs6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                int i4;
                xj6 xj6Var2;
                xj6 xj6Var3;
                ut6 ut6Var = ut6.this;
                ut6Var.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                boolean z = tLObject instanceof und;
                int i5 = i3;
                byte b = 1;
                if (z) {
                    und undVar = (und) tLObject;
                    xj6 xj6Var4 = new xj6();
                    for (int i6 = 0; i6 < undVar.users.size(); i6++) {
                        w8d w8dVar = undVar.users.get(i6);
                        xj6Var4.k(w8dVar.id, w8dVar);
                    }
                    xj6 xj6Var5 = new xj6();
                    for (int i7 = 0; i7 < undVar.chats.size(); i7++) {
                        jlb jlbVar = undVar.chats.get(i7);
                        xj6Var5.k(jlbVar.id, jlbVar);
                    }
                    ut6Var.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                    ut6Var.getMessagesController().o4(undVar.users, false);
                    ut6Var.getMessagesController().h4(undVar.chats, false);
                    int size = undVar.messages.size();
                    int i8 = 0;
                    while (i8 < size) {
                        a9c a9cVar = undVar.messages.get(i8);
                        if ((a9cVar instanceof ogc) || (a9cVar instanceof mgc)) {
                            xj6Var2 = xj6Var4;
                            xj6Var3 = xj6Var5;
                        } else {
                            arrayList.add(Integer.valueOf(a9cVar.id));
                            xj6Var2 = xj6Var4;
                            xj6Var3 = xj6Var5;
                            hashMap.put(Integer.valueOf(a9cVar.id), new n57(ut6Var.currentAccount, a9cVar, xj6Var2, xj6Var3, false, false));
                        }
                        i8++;
                        xj6Var4 = xj6Var2;
                        xj6Var5 = xj6Var3;
                    }
                    if (i5 != 0 && arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(i5));
                    }
                    r5 = undVar.messages.size() < reeVar.limit;
                    i4 = Math.max(undVar.count, undVar.messages.size());
                } else if (i5 != 0) {
                    arrayList.add(Integer.valueOf(i5));
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                int i9 = i4;
                boolean z2 = r5;
                hg7 messagesStorage = ut6Var.getMessagesStorage();
                long j3 = j;
                messagesStorage.k2(j3, arrayList, true, i9, i, z2, hashMap);
                pm.h3(new ur6(ut6Var, j3, b));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(jpd jpdVar) {
        boolean z;
        boolean z2;
        jpd jpdVar2 = (jpd) this.M.f(jpdVar.set.id);
        String str = (String) this.V.f(jpdVar.set.id);
        if (str != null) {
            this.U.put(str, jpdVar);
            K1(str, jpdVar, (int) (System.currentTimeMillis() / 1000));
        }
        if (jpdVar2 == null) {
            jpdVar2 = (jpd) this.R.get(jpdVar.set.short_name);
        }
        if (jpdVar2 == null) {
            jpdVar2 = (jpd) this.Q.f(jpdVar.set.id);
            if (jpdVar2 != null) {
                z = true;
                if (jpdVar2 == null) {
                    if ("AnimatedEmojies".equals(jpdVar.set.short_name)) {
                        jpdVar2.documents = jpdVar.documents;
                        jpdVar2.packs = jpdVar.packs;
                        jpdVar2.set = jpdVar.set;
                        pm.h3(new tq6(this, jpdVar, (byte) 2));
                        z2 = true;
                    } else {
                        xj6 xj6Var = new xj6();
                        int size = jpdVar.documents.size();
                        for (int i = 0; i < size; i++) {
                            dsb dsbVar = jpdVar.documents.get(i);
                            xj6Var.k(dsbVar.id, dsbVar);
                        }
                        int size2 = jpdVar2.documents.size();
                        z2 = false;
                        for (int i3 = 0; i3 < size2; i3++) {
                            dsb dsbVar2 = (dsb) xj6Var.f(jpdVar2.documents.get(i3).id);
                            if (dsbVar2 != null) {
                                jpdVar2.documents.set(i3, dsbVar2);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            getMessagesStorage().a.b(new tq6(this, jpdVar2, (byte) 3));
                            return;
                        }
                        uzc uzcVar = jpdVar.set;
                        int i4 = uzcVar.masks ? 1 : uzcVar.emojis ? 5 : 0;
                        ArrayList[] arrayListArr = this.K;
                        ArrayList arrayList = arrayListArr[i4];
                        int[] iArr = this.c0;
                        int i5 = iArr[i4];
                        long[] jArr = this.b0;
                        O1(i4, i5, jArr[i4], arrayList);
                        if ("AnimatedEmojies".equals(jpdVar.set.short_name)) {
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
        if (jpdVar2 == null) {
        }
    }

    public final pt6 V(long j, long j3) {
        if (!this.T1) {
            Set<Map.Entry<String, ?>> entrySet = a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).getAll().entrySet();
            this.U1.b();
            for (Map.Entry<String, ?> entry : entrySet) {
                String key = entry.getKey();
                String str = (String) entry.getValue();
                pt6 pt6Var = null;
                if (str != null) {
                    try {
                        if (str.startsWith("@")) {
                            String[] split = str.substring(1).split("\n");
                            if (split.length >= 5) {
                                pt6 pt6Var2 = new pt6();
                                pt6Var2.a = split[0];
                                pt6Var2.b = Long.parseLong(split[3]);
                                if (split[4].contains(";")) {
                                    String[] split2 = split[4].split(";");
                                    pt6Var2.c = Integer.parseInt(split2[0]) != 0;
                                    pt6Var2.d = Float.parseFloat(split2[1]);
                                    pt6Var2.e = Float.parseFloat(split2[2]);
                                } else {
                                    pt6Var2.c = Integer.parseInt(split[4]) != 0;
                                    pt6Var2.d = 0.0f;
                                    pt6Var2.e = 1.0f;
                                }
                                pt6Var = pt6Var2;
                            }
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                if (pt6Var != null) {
                    this.U1.k(Long.parseLong(key), pt6Var);
                }
            }
            this.T1 = true;
        }
        return (pt6) this.U1.f(Objects.hash(Long.valueOf(j), Long.valueOf(j3)));
    }

    public final void V0(boolean z) {
        this.I = true;
        if (z) {
            getMessagesStorage().a.b(new kt6(this, (byte) 18));
        } else {
            getConnectionsManager().sendRequest(new jwd((byte) 26), new qq6(this, (byte) 9));
        }
    }

    public final void V1(final long j, final long j3, ysb ysbVar, a9c a9cVar, boolean z) {
        a9c a9cVar2;
        String str;
        v3c v3cVar;
        jlb O0;
        String str2;
        if (getMessagesController().z2(j) && j3 == 0 && TextUtils.isEmpty(ysbVar.message)) {
            v3c v3cVar2 = ysbVar.reply_to;
            if (v3cVar2 instanceof x3c) {
                ((x3c) v3cVar2).reply_to_msg_id = 0;
            }
        }
        SharedPreferences sharedPreferences = this.z1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        rd7 messagesController = getMessagesController();
        xj6 xj6Var = this.x1;
        xj6 xj6Var2 = this.y1;
        if (ysbVar == null || (ysbVar instanceof atb)) {
            xj6 xj6Var3 = (xj6) xj6Var.f(j);
            if (xj6Var3 != null) {
                xj6Var3.l(j3);
                if (xj6Var3.m() == 0) {
                    xj6Var.l(j);
                }
            }
            xj6 xj6Var4 = (xj6) xj6Var2.f(j);
            if (xj6Var4 != null) {
                xj6Var4.l(j3);
                if (xj6Var4.m() == 0) {
                    xj6Var2.l(j);
                }
            }
            if (j3 == 0) {
                sharedPreferences.edit().remove(String.valueOf(j)).remove("r_" + j).commit();
            } else {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                StringBuilder o = qm8.o(j, "t_", "_");
                o.append(j3);
                SharedPreferences.Editor remove = edit2.remove(o.toString());
                StringBuilder o2 = qm8.o(j, "rt_", "_");
                o2.append(j3);
                remove.remove(o2.toString()).commit();
            }
            xj6 xj6Var5 = messagesController.W;
            krb krbVar = (krb) xj6Var5.f(j);
            if (krbVar != null && krbVar.top_message == 0) {
                xj6Var5.l(krbVar.id);
                messagesController.y.remove(krbVar);
            }
        } else {
            xj6 xj6Var6 = (xj6) xj6Var.f(j);
            if (xj6Var6 == null) {
                xj6Var6 = new xj6();
                xj6Var.k(j, xj6Var6);
            }
            xj6Var6.k(j3, ysbVar);
            if (j3 == 0) {
                messagesController.j4(j, ysbVar);
            }
            try {
                SerializedData serializedData = new SerializedData(ysbVar.getObjectSize());
                ysbVar.serializeToStream(serializedData);
                if (j3 == 0) {
                    str2 = String.valueOf(j);
                } else {
                    str2 = "t_" + j + "_" + j3;
                }
                edit.putString(str2, Utilities.f(serializedData.toByteArray()));
                serializedData.cleanup();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        xj6 xj6Var7 = (xj6) xj6Var2.f(j);
        w8d w8dVar = null;
        if (a9cVar != null || ysbVar == null || ysbVar.reply_to == null) {
            if (ysbVar != null && ysbVar.reply_to == null) {
                a9cVar2 = null;
            }
            a9cVar2 = a9cVar;
        } else {
            if (xj6Var7 != null) {
                a9cVar2 = (a9c) xj6Var7.f(j3);
            }
            a9cVar2 = a9cVar;
        }
        if (a9cVar2 == null) {
            if (xj6Var7 != null) {
                xj6Var7.l(j3);
                if (xj6Var7.m() == 0) {
                    xj6Var2.l(j);
                }
            }
            if (j3 == 0) {
                edit.remove("r_" + j);
            } else {
                StringBuilder o3 = qm8.o(j, "rt_", "_");
                o3.append(j3);
                edit.remove(o3.toString());
            }
        } else {
            if (xj6Var7 == null) {
                xj6Var7 = new xj6();
                xj6Var2.k(j, xj6Var7);
            }
            xj6Var7.k(j3, a9cVar2);
            try {
                SerializedData serializedData2 = new SerializedData(a9cVar2.getObjectSize());
                a9cVar2.serializeToStream(serializedData2);
                if (j3 == 0) {
                    str = "r_" + j;
                } else {
                    str = "rt_" + j + "_" + j3;
                }
                edit.putString(str, Utilities.f(serializedData2.toByteArray()));
                serializedData2.cleanup();
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
        }
        edit.commit();
        if (z) {
            if (j3 == 0 || getMessagesController().z2(j)) {
                if (ysbVar != null && (v3cVar = ysbVar.reply_to) != null && v3cVar.reply_to_msg_id != 0 && (a9cVar2 == null || ((a9cVar2.reply_to instanceof bgc) && a9cVar2.replyMessage == null))) {
                    final long m = (v3cVar.flags & 2) != 0 ? pth.m(v3cVar.reply_to_peer_id) : j;
                    if (pth.D(m)) {
                        w8dVar = getMessagesController().b2(Long.valueOf(m));
                        O0 = null;
                    } else {
                        O0 = getMessagesController().O0(Long.valueOf(-m));
                    }
                    if (w8dVar != null || O0 != null) {
                        final long j4 = lc2.T(O0) ? O0.id : 0L;
                        final int i = ysbVar.reply_to.reply_to_msg_id;
                        getMessagesStorage().a.b(new Runnable() { // from class: fr6
                            @Override // java.lang.Runnable
                            public final void run() {
                                a9c a9cVar3;
                                NativeByteBuffer byteBufferValue;
                                final ut6 ut6Var = ut6.this;
                                int i3 = i;
                                long j5 = m;
                                try {
                                    SQLiteDatabase sQLiteDatabase = ut6Var.getMessagesStorage().b;
                                    Locale locale = Locale.US;
                                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, replydata FROM messages_v2 WHERE mid = " + i3 + " and uid = " + j5, new Object[0]);
                                    a9c a9cVar4 = null;
                                    if (queryFinalized.next()) {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            a9cVar3 = a9c.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            pvd.b(a9cVar3, byteBufferValue2, ut6Var.getUserConfig().n);
                                            byteBufferValue2.reuse();
                                        } else {
                                            a9cVar3 = null;
                                        }
                                        if (a9cVar3 != null) {
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            xj6 xj6Var8 = new xj6();
                                            xj6 xj6Var9 = new xj6();
                                            try {
                                                agc agcVar = a9cVar3.reply_to;
                                                if (agcVar != null && agcVar.reply_to_msg_id != 0) {
                                                    if (!queryFinalized.isNull(1) && (byteBufferValue = queryFinalized.byteBufferValue(1)) != null) {
                                                        a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        a9cVar3.replyMessage = TLdeserialize;
                                                        pvd.b(TLdeserialize, byteBufferValue, ut6Var.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        a9c a9cVar5 = a9cVar3.replyMessage;
                                                        if (a9cVar5 != null) {
                                                            hg7.d(a9cVar5, arrayList, arrayList2, null);
                                                        }
                                                    }
                                                    if (a9cVar3.replyMessage == null) {
                                                        hg7.c(a9cVar3, xj6Var8, xj6Var9);
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                ut6Var.getMessagesStorage().p(e4, true);
                                            }
                                            ut6Var.getMessagesStorage().P0(xj6Var8, xj6Var9, arrayList, arrayList2, 0);
                                        }
                                        a9cVar4 = a9cVar3;
                                    }
                                    queryFinalized.dispose();
                                    final long j6 = j;
                                    final long j7 = j3;
                                    if (a9cVar4 != null) {
                                        pm.h3(new j50((Object) ut6Var, j6, j7, (Object) a9cVar4, (byte) 7));
                                        return;
                                    }
                                    long j8 = j4;
                                    if (j8 == 0) {
                                        ebe ebeVar = new ebe();
                                        ebeVar.id.add(rd7.l1(i3));
                                        final byte b = 1;
                                        ut6Var.getConnectionsManager().sendRequest(ebeVar, new RequestDelegate() { // from class: vr6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, bvb bvbVar) {
                                                a9c a9cVar6;
                                                a9c a9cVar7;
                                                switch (b) {
                                                    case 0:
                                                        if (bvbVar == null) {
                                                            und undVar = (und) tLObject;
                                                            if (!undVar.messages.isEmpty() && (a9cVar6 = undVar.messages.get(0)) != null) {
                                                                pm.h3(new j50((Object) ut6Var, j6, j7, (Object) a9cVar6, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        if (bvbVar == null) {
                                                            und undVar2 = (und) tLObject;
                                                            if (!undVar2.messages.isEmpty() && (a9cVar7 = undVar2.messages.get(0)) != null) {
                                                                pm.h3(new j50((Object) ut6Var, j6, j7, (Object) a9cVar7, (byte) 7));
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    z2e z2eVar = new z2e();
                                    z2eVar.channel = ut6Var.getMessagesController().j1(j8);
                                    z2eVar.id.add(rd7.l1(i3));
                                    final byte b3 = 0;
                                    ut6Var.getConnectionsManager().sendRequest(z2eVar, new RequestDelegate() { // from class: vr6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            a9c a9cVar6;
                                            a9c a9cVar7;
                                            switch (b3) {
                                                case 0:
                                                    if (bvbVar == null) {
                                                        und undVar = (und) tLObject;
                                                        if (!undVar.messages.isEmpty() && (a9cVar6 = undVar.messages.get(0)) != null) {
                                                            pm.h3(new j50((Object) ut6Var, j6, j7, (Object) a9cVar6, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    if (bvbVar == null) {
                                                        und undVar2 = (und) tLObject;
                                                        if (!undVar2.messages.isEmpty() && (a9cVar7 = undVar2.messages.get(0)) != null) {
                                                            pm.h3(new j50((Object) ut6Var, j6, j7, (Object) a9cVar7, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                } catch (Exception e5) {
                                    xc4.g(e5, true);
                                }
                            }
                        });
                    }
                }
                getNotificationCenter().k(jq7.Y0, Long.valueOf(j));
            }
        }
    }

    public final dsb W(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String replace = charSequence.toString().replace("️", "");
        ArrayList u0 = u0(4);
        int size = u0.size();
        for (int i = 0; i < size; i++) {
            jpd jpdVar = (jpd) u0.get(i);
            int size2 = jpdVar.packs.size();
            for (int i3 = 0; i3 < size2; i3++) {
                tzc tzcVar = jpdVar.packs.get(i3);
                if (!tzcVar.documents.isEmpty() && TextUtils.equals(tzcVar.emoticon, replace)) {
                    return (dsb) this.L[4].f(tzcVar.documents.get(0).longValue());
                }
            }
        }
        return null;
    }

    public final void W0(boolean z, Integer num) {
        this.w = true;
        if (z) {
            getMessagesStorage().a.b(new kt6(this, (byte) 15));
            return;
        }
        q9e q9eVar = new q9e();
        q9eVar.hash = num != null ? num.intValue() : this.f;
        getConnectionsManager().sendRequest(q9eVar, new qq6(this, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0208, code lost:
    
        if (r0.story_id == r10.story_id) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x023a, code lost:
    
        if (r10.b != r14.b) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x024c, code lost:
    
        if (r0.rejected == r8.rejected) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01eb, code lost:
    
        if (r0.reply_to_msg_id == r10.reply_to_msg_id) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e5, code lost:
    
        if ((r8 == r14 ? true : (r8 == null || r14 == null) ? false : android.text.TextUtils.equals(el9.i(r8, null), el9.i(r14, null))) != false) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(long j, long j3, CharSequence charSequence, ArrayList arrayList, a9c a9cVar, bu1 bu1Var, g1d g1dVar, long j4, boolean z, boolean z2, prc prcVar) {
        v3c v3cVar;
        boolean equals;
        a9c a9cVar2 = (getMessagesController().z2(j) && j3 == 0) ? null : a9cVar;
        ysb atbVar = (TextUtils.isEmpty(charSequence) && a9cVar2 == null && prcVar == null) ? new atb() : new zsb();
        atbVar.rich_message = prcVar;
        atbVar.date = (int) (System.currentTimeMillis() / 1000);
        atbVar.message = charSequence == null ? "" : charSequence.toString();
        atbVar.no_webpage = z;
        if (j4 != 0) {
            atbVar.flags |= 128;
            atbVar.effect = j4;
        }
        if (a9cVar2 != null) {
            x3c x3cVar = new x3c();
            atbVar.reply_to = x3cVar;
            atbVar.flags |= 16;
            x3cVar.reply_to_msg_id = a9cVar2.id;
            if (bu1Var != null) {
                boolean z3 = bu1Var.m;
                if (z3) {
                    ArrayList arrayList2 = bu1Var.n;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        atbVar.reply_to.quote_rich = new ArrayList<>(bu1Var.n);
                        v3c v3cVar2 = atbVar.reply_to;
                        v3cVar2.flags |= 16;
                        v3cVar2.quote_offset = z3 ? bu1Var.o : bu1Var.b;
                    }
                } else {
                    String str = bu1Var.i;
                    x3cVar.quote_text = str;
                    if (str != null) {
                        x3cVar.flags |= 20;
                        x3cVar.quote_offset = bu1Var.b;
                    }
                    ArrayList<wcc> arrayList3 = bu1Var.j;
                    x3cVar.quote_entities = arrayList3;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        atbVar.reply_to.quote_entities = new ArrayList<>(atbVar.reply_to.quote_entities);
                        atbVar.reply_to.flags |= 8;
                    }
                }
                n57 n57Var = bu1Var.a;
                if (n57Var != null && n57Var.k != null) {
                    ylc C1 = getMessagesController().C1(j);
                    ylc ylcVar = bu1Var.a.k.peer_id;
                    if (!n57.L5(C1, ylcVar)) {
                        v3c v3cVar3 = atbVar.reply_to;
                        v3cVar3.flags |= 2;
                        v3cVar3.reply_to_peer_id = getMessagesController().p1(ylcVar);
                    }
                }
            } else if (j != n57.E0(a9cVar2)) {
                v3c v3cVar4 = atbVar.reply_to;
                v3cVar4.flags |= 2;
                v3cVar4.reply_to_peer_id = getMessagesController().p1(getMessagesController().C1(n57.E0(a9cVar2)));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            atbVar.entities = arrayList;
            atbVar.flags |= 8;
        }
        jlb O0 = rd7.w1(this.currentAccount).O0(Long.valueOf(-j));
        if (lc2.p0(O0) && lc2.A(this.currentAccount, O0, 24)) {
            atbVar.flags |= 16;
            v3c v3cVar5 = atbVar.reply_to;
            if (v3cVar5 == null) {
                d4c d4cVar = new d4c();
                atbVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = getMessagesController().n1(j3);
            } else {
                v3cVar5.monoforum_peer_id = getMessagesController().n1(j3);
            }
        }
        if (g1dVar != null) {
            atbVar.suggested_post = g1dVar;
        }
        xj6 xj6Var = (xj6) this.x1.f(j);
        ysb ysbVar = xj6Var == null ? null : (ysb) xj6Var.f(j3);
        if (!z2) {
            if (ysbVar != null) {
                if (ysbVar.message.equals(atbVar.message)) {
                    v3c v3cVar6 = ysbVar.reply_to;
                    v3c v3cVar7 = atbVar.reply_to;
                    if (v3cVar6 != v3cVar7) {
                        boolean z4 = v3cVar6 instanceof x3c;
                        if (z4 == (v3cVar7 instanceof x3c)) {
                            if (z4) {
                                if (n57.K5(v3cVar6.reply_to_peer_id, v3cVar7.reply_to_peer_id) && TextUtils.equals(v3cVar6.quote_text, v3cVar7.quote_text)) {
                                    ArrayList<qrc> arrayList4 = v3cVar6.quote_rich;
                                    if (arrayList4 != null || v3cVar7.quote_rich != null) {
                                        ArrayList<qrc> arrayList5 = v3cVar7.quote_rich;
                                    }
                                }
                            } else if (v3cVar6 instanceof e4c) {
                                if (v3cVar7 instanceof e4c) {
                                    e4c e4cVar = (e4c) v3cVar6;
                                    e4c e4cVar2 = (e4c) v3cVar7;
                                    if (n57.K5(e4cVar.peer, e4cVar2.peer)) {
                                    }
                                }
                            }
                        }
                    }
                    g1d g1dVar2 = ysbVar.suggested_post;
                    g1d g1dVar3 = atbVar.suggested_post;
                    if (g1dVar2 != g1dVar3) {
                        if ((g1dVar2 == null) == (g1dVar3 == null)) {
                            ayc aycVar = g1dVar2.price;
                            ayc aycVar2 = g1dVar3.price;
                            wk m = wk.m(aycVar);
                            wk m2 = wk.m(aycVar2);
                            if (m != m2) {
                                if (m != null) {
                                    if (m2 != null) {
                                        if (m.a == m2.a) {
                                        }
                                    }
                                }
                                if (g1dVar2.schedule_date == g1dVar3.schedule_date) {
                                    if (g1dVar2.accepted == g1dVar3.accepted) {
                                    }
                                }
                            }
                        }
                    }
                    prc prcVar2 = ysbVar.rich_message;
                    prc prcVar3 = atbVar.rich_message;
                    if (prcVar2 == prcVar3) {
                        equals = true;
                    } else {
                        if ((prcVar2 == null) == (prcVar3 == null)) {
                            try {
                                SerializedData serializedData = new SerializedData(prcVar2.getObjectSize());
                                SerializedData serializedData2 = new SerializedData(prcVar3.getObjectSize());
                                prcVar2.serializeToStream(serializedData);
                                prcVar3.serializeToStream(serializedData2);
                                equals = Arrays.equals(serializedData.toByteArray(), serializedData2.toByteArray());
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        }
                        equals = false;
                    }
                    if (equals && ysbVar.no_webpage == atbVar.no_webpage && ysbVar.effect == atbVar.effect) {
                        return;
                    }
                }
            } else if (TextUtils.isEmpty(atbVar.message) && (((v3cVar = atbVar.reply_to) == null || v3cVar.reply_to_msg_id == 0) && atbVar.effect == 0 && atbVar.rich_message == null && atbVar.suggested_post == null)) {
                return;
            }
        }
        V1(j, j3, atbVar, a9cVar2, false);
        if (j3 == 0 || lc2.c0(O0) || lc2.p0(O0)) {
            if (!pth.B(j)) {
                oee oeeVar = new oee();
                oeeVar.entities = new ArrayList<>();
                oeeVar.peer = getMessagesController().n1(j);
                oeeVar.message = atbVar.message;
                oeeVar.no_webpage = atbVar.no_webpage;
                oeeVar.reply_to = atbVar.reply_to;
                oeeVar.suggested_post = atbVar.suggested_post;
                oeeVar.entities = atbVar.entities;
                prc prcVar4 = atbVar.rich_message;
                if (prcVar4 != null) {
                    h4c h4cVar = new h4c();
                    h4cVar.rtl = prcVar4.rtl;
                    h4cVar.blocks = new ArrayList<>(prcVar4.blocks.size());
                    for (int i = 0; i < prcVar4.blocks.size(); i++) {
                        h4cVar.blocks.add(u6a.x0(prcVar4.blocks.get(i)));
                    }
                    ArrayList<TLRPC.Photo> arrayList6 = prcVar4.photos;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        for (int i3 = 0; i3 < prcVar4.photos.size(); i3++) {
                            TLRPC.Photo photo = prcVar4.photos.get(i3);
                            h3c h3cVar = new h3c((byte) 0);
                            h3cVar.id = photo.id;
                            h3cVar.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            h3cVar.file_reference = bArr;
                            h4cVar.photos.add(h3cVar);
                        }
                        h4cVar.flags |= 4;
                    }
                    ArrayList<dsb> arrayList7 = prcVar4.documents;
                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                        for (int i4 = 0; i4 < prcVar4.documents.size(); i4++) {
                            dsb dsbVar = prcVar4.documents.get(i4);
                            izb izbVar = new izb((byte) 0);
                            izbVar.id = dsbVar.id;
                            izbVar.access_hash = dsbVar.access_hash;
                            byte[] bArr2 = dsbVar.file_reference;
                            if (bArr2 == null) {
                                bArr2 = new byte[0];
                            }
                            izbVar.file_reference = bArr2;
                            h4cVar.documents.add(izbVar);
                        }
                        h4cVar.flags |= 8;
                    }
                    oeeVar.rich_message = h4cVar;
                }
                if ((atbVar.flags & 128) != 0) {
                    oeeVar.effect = atbVar.effect;
                    oeeVar.flags |= 128;
                }
                getConnectionsManager().sendRequest(oeeVar, new gf1((byte) 2));
            }
            getMessagesController().m5(null);
            getNotificationCenter().k(jq7.r, new Object[0]);
        }
    }

    public final void X(String[] strArr, String str, boolean z, rt6 rt6Var, boolean z2) {
        Y(strArr, str, z, rt6Var, z2, false, false, false, null);
    }

    public final void Y(final String[] strArr, final String str, final boolean z, final rt6 rt6Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Integer num) {
        if (TextUtils.isEmpty(str) || strArr == null) {
            rt6Var.c(null, new ArrayList());
        } else {
            final ArrayList arrayList = new ArrayList(lw3.i);
            getMessagesStorage().a.b(new Runnable() { // from class: fs6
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
                    ut6 ut6Var = ut6.this;
                    String[] strArr2 = strArr;
                    rt6 rt6Var2 = rt6Var;
                    ArrayList arrayList3 = new ArrayList();
                    HashMap hashMap = new HashMap();
                    boolean z6 = false;
                    String str3 = null;
                    for (String str4 : strArr2) {
                        try {
                            arrayList2 = ut6Var.getMessagesStorage().b.queryFinalized("SELECT alias FROM emoji_keywords_info_v2 WHERE lang = ?", str4);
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
                        xc4.g(e, true);
                        Collections.sort(arrayList2, new hu4(arrayList, (byte) 2));
                        if (z2) {
                        }
                    }
                    if (!z6) {
                        pm.h3(new x95(ut6Var, strArr2, rt6Var2, arrayList3, (byte) 28));
                        return;
                    }
                    arrayList2 = arrayList3;
                    boolean z7 = z4;
                    String str5 = str;
                    if (z7) {
                        int[] iArr = new int[1];
                        ArrayList j = lw3.j(str5, iArr);
                        if (iArr[0] > 0) {
                            for (int i = 0; i < j.size(); i++) {
                                String charSequence = ((jw3) j.get(i)).c.toString();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= arrayList2.size()) {
                                        qt6 qt6Var = new qt6();
                                        qt6Var.a = charSequence;
                                        qt6Var.b = "";
                                        arrayList2.add(qt6Var);
                                        break;
                                    }
                                    if (!TextUtils.equals(((qt6) arrayList2.get(i3)).a, charSequence)) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    String lowerCase = str5.toLowerCase();
                    for (int i4 = 0; i4 < 2; i4++) {
                        if (i4 == 1) {
                            String S0 = md6.D0().S0(lowerCase, false, false);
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
                            queryFinalized = ut6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword = ?", lowerCase);
                        } else if (str2 != null) {
                            queryFinalized = ut6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword >= ? AND keyword < ?", lowerCase, str2);
                        } else {
                            lowerCase = lowerCase + "%";
                            queryFinalized = ut6Var.getMessagesStorage().b.queryFinalized("SELECT emoji, keyword FROM emoji_keywords_v2 WHERE keyword LIKE ?", lowerCase);
                        }
                        while (queryFinalized.next()) {
                            String replace = queryFinalized.stringValue(0).replace("️", "");
                            if (hashMap.get(replace) == null) {
                                hashMap.put(replace, Boolean.TRUE);
                                qt6 qt6Var2 = new qt6();
                                qt6Var2.a = replace;
                                qt6Var2.b = queryFinalized.stringValue(1);
                                arrayList2.add(qt6Var2);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    Collections.sort(arrayList2, new hu4(arrayList, (byte) 2));
                    if (z2) {
                        pm.h3(new qs6(rt6Var2, arrayList2, str3, (byte) 1));
                    } else {
                        ut6Var.R(arrayList2, num, z3, z5, new qs6(rt6Var2, arrayList2, str3, (byte) 0));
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
            final SharedPreferences l = op1.l(new StringBuilder("recent_reactions_"), this.currentAccount, a.b, 0);
            final SharedPreferences l2 = op1.l(new StringBuilder("top_reactions_"), this.currentAccount, a.b, 0);
            this.I1.clear();
            this.J1.clear();
            this.I1.addAll(X0(l));
            this.J1.addAll(X0(l2));
            final byte b3 = 1;
            this.L1 = true;
            this.M1 = true;
            final boolean[] zArr = new boolean[2];
            ube ubeVar = new ube();
            ubeVar.hash = l.getLong("hash", 0L);
            ubeVar.limit = 50;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ubeVar, new RequestDelegate(this) { // from class: at6
                public final /* synthetic */ ut6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    switch (b) {
                        case 0:
                            final byte b4 = 1;
                            final ut6 ut6Var = this.b;
                            final SharedPreferences sharedPreferences = l;
                            final boolean[] zArr2 = zArr;
                            pm.h3(new Runnable() { // from class: ft6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    boolean[] zArr3 = zArr2;
                                    SharedPreferences sharedPreferences2 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    bvb bvbVar2 = bvbVar;
                                    ut6 ut6Var2 = ut6Var;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList = ut6Var2.J1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar = (kod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(kodVar.reactions);
                                                ut6.X1(sharedPreferences2, kodVar.hash, kodVar.reactions);
                                            }
                                            zArr3[1] = true;
                                            if (zArr3[0]) {
                                                ut6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = ut6Var2.I1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar2 = (kod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(kodVar2.reactions);
                                                ut6.X1(sharedPreferences2, kodVar2.hash, kodVar2.reactions);
                                            }
                                            zArr3[0] = true;
                                            if (zArr3[1]) {
                                                ut6Var2.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 0;
                            final ut6 ut6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l;
                            final boolean[] zArr3 = zArr;
                            pm.h3(new Runnable() { // from class: ft6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    bvb bvbVar2 = bvbVar;
                                    ut6 ut6Var22 = ut6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = ut6Var22.J1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar = (kod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(kodVar.reactions);
                                                ut6.X1(sharedPreferences22, kodVar.hash, kodVar.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                ut6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = ut6Var22.I1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar2 = (kod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(kodVar2.reactions);
                                                ut6.X1(sharedPreferences22, kodVar2.hash, kodVar2.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                ut6Var22.L1 = false;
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
            oce oceVar = new oce();
            oceVar.hash = l2.getLong("hash", 0L);
            oceVar.limit = 100;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(oceVar, new RequestDelegate(this) { // from class: at6
                public final /* synthetic */ ut6 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    switch (b3) {
                        case 0:
                            final byte b4 = 1;
                            final ut6 ut6Var = this.b;
                            final SharedPreferences sharedPreferences = l2;
                            final boolean[] zArr2 = zArr;
                            pm.h3(new Runnable() { // from class: ft6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    boolean[] zArr32 = zArr2;
                                    SharedPreferences sharedPreferences22 = sharedPreferences;
                                    TLObject tLObject2 = tLObject;
                                    bvb bvbVar2 = bvbVar;
                                    ut6 ut6Var22 = ut6Var;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = ut6Var22.J1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar = (kod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(kodVar.reactions);
                                                ut6.X1(sharedPreferences22, kodVar.hash, kodVar.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                ut6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = ut6Var22.I1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar2 = (kod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(kodVar2.reactions);
                                                ut6.X1(sharedPreferences22, kodVar2.hash, kodVar2.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                ut6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b5 = 0;
                            final ut6 ut6Var2 = this.b;
                            final SharedPreferences sharedPreferences2 = l2;
                            final boolean[] zArr3 = zArr;
                            pm.h3(new Runnable() { // from class: ft6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    boolean[] zArr32 = zArr3;
                                    SharedPreferences sharedPreferences22 = sharedPreferences2;
                                    TLObject tLObject2 = tLObject;
                                    bvb bvbVar2 = bvbVar;
                                    ut6 ut6Var22 = ut6Var2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = ut6Var22.J1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar = (kod) tLObject2;
                                                arrayList.clear();
                                                arrayList.addAll(kodVar.reactions);
                                                ut6.X1(sharedPreferences22, kodVar.hash, kodVar.reactions);
                                            }
                                            zArr32[1] = true;
                                            if (zArr32[0]) {
                                                ut6Var22.L1 = false;
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList2 = ut6Var22.I1;
                                            if (bvbVar2 == null && (tLObject2 instanceof kod)) {
                                                kod kodVar2 = (kod) tLObject2;
                                                arrayList2.clear();
                                                arrayList2.addAll(kodVar2.reactions);
                                                ut6.X1(sharedPreferences22, kodVar2.hash, kodVar2.reactions);
                                            }
                                            zArr32[0] = true;
                                            if (zArr32[1]) {
                                                ut6Var22.L1 = false;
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

    public final void Y1(xj6 xj6Var, ArrayList arrayList, boolean z) {
        getMessagesStorage().a.b(new hi((Object) this, z, (Object) arrayList, (Object) xj6Var, (byte) 25));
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
                            rdc rdcVar = new rdc();
                            int i13 = i10 ^ 1;
                            rdcVar.offset = i6 + i13;
                            rdcVar.length = ((((indexOf - i6) - 3) - (substring.length() + (!substring.isEmpty()))) + i13) - i4;
                            if (!TextUtils.isEmpty(substring) && substring.trim().length() != 0) {
                                str = substring;
                            }
                            rdcVar.language = str;
                            arrayList.add(rdcVar);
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
                        if (!(charSequence2 instanceof Spanned) || ((uj2[]) ((Spanned) charSequence2).getSpans(Utilities.j(i6, charSequence2.length(), 0), Utilities.j(i14, charSequenceArr[0].length(), 0), uj2.class)).length <= 0) {
                            CharSequence h25 = h2(0, i6, charSequenceArr[0]);
                            CharSequence h26 = h2(i14, indexOf, charSequenceArr[0]);
                            CharSequence charSequence3 = charSequenceArr[0];
                            charSequenceArr[0] = pm.C(h25, h26, h2(indexOf + 1, charSequence3.length(), charSequence3));
                            edc edcVar = new edc();
                            edcVar.offset = i6;
                            edcVar.length = (indexOf - i6) - 1;
                            arrayList.add(edcVar);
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
            edc edcVar2 = new edc();
            edcVar2.offset = i6;
            edcVar2.length = 1;
            arrayList.add(edcVar2);
        }
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence5;
            vte[] vteVarArr = (vte[]) spanned.getSpans(0, charSequence5.length(), vte.class);
            if (vteVarArr != null && vteVarArr.length > 0) {
                for (vte vteVar : vteVarArr) {
                    int spanStart = spanned.getSpanStart(vteVar);
                    int spanEnd = spanned.getSpanEnd(vteVar);
                    if (!B(spanStart, arrayList, false) && !B(spanEnd, arrayList, true)) {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (0; i3 < size; i3 + 1) {
                                wcc wccVar = (wcc) arrayList.get(i3);
                                int i15 = wccVar.offset;
                                i3 = (i15 <= spanStart || i15 + wccVar.length > spanEnd) ? i3 + 1 : 0;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        e(vteVar.b.a, spanStart, spanEnd, arrayList);
                    }
                }
            }
            gff[] gffVarArr = (gff[]) spanned.getSpans(0, charSequenceArr[0].length(), gff.class);
            if (gffVarArr != null && gffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i16 = 0; i16 < gffVarArr.length; i16++) {
                    xcc xccVar = new xcc();
                    rd7 messagesController = getMessagesController();
                    xccVar.user_id = messagesController.u1(messagesController.b2(Utilities.B(gffVarArr[i16].getURL())));
                    xccVar.offset = spanned.getSpanStart(gffVarArr[i16]);
                    xccVar.length = Math.min(spanned.getSpanEnd(gffVarArr[i16]), charSequenceArr[0].length()) - xccVar.offset;
                    if (charSequenceArr[0].charAt((r10 + r7) - 1) == ' ') {
                        xccVar.length--;
                    }
                    arrayList.add(xccVar);
                }
            }
            fff[] fffVarArr = (fff[]) spanned.getSpans(0, charSequenceArr[0].length(), fff.class);
            if (fffVarArr != null && fffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (int i17 = 0; i17 < fffVarArr.length; i17++) {
                    udc udcVar = new udc();
                    udcVar.offset = spanned.getSpanStart(fffVarArr[i17]);
                    udcVar.length = Math.min(spanned.getSpanEnd(fffVarArr[i17]), charSequenceArr[0].length()) - udcVar.offset;
                    udcVar.url = fffVarArr[i17].getURL();
                    arrayList.add(udcVar);
                    ute uteVar = fffVarArr[i17].a;
                    if (uteVar != null) {
                        int i18 = uteVar.a;
                        int i19 = udcVar.offset;
                        e(i18, i19, udcVar.length + i19, arrayList);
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
                            fdc fdcVar = new fdc();
                            fdcVar.offset = spanned.getSpanStart(pnVar);
                            fdcVar.length = Math.min(spanned.getSpanEnd(pnVar), charSequenceArr[0].length()) - fdcVar.offset;
                            fdcVar.document_id = pnVar.getDocumentId();
                            fdcVar.document = pnVar.document;
                            arrayList.add(fdcVar);
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                }
            }
            uj2[] uj2VarArr = (uj2[]) spanned.getSpans(0, charSequenceArr[0].length(), uj2.class);
            if (uj2VarArr != null && uj2VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (uj2 uj2Var : uj2VarArr) {
                    if (uj2Var != null) {
                        try {
                            rdc rdcVar2 = new rdc();
                            rdcVar2.offset = spanned.getSpanStart(uj2Var);
                            rdcVar2.length = Math.min(spanned.getSpanEnd(uj2Var), charSequenceArr[0].length()) - rdcVar2.offset;
                            rdcVar2.language = uj2Var.a;
                            arrayList.add(rdcVar2);
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                        }
                    }
                }
            }
            d39[] d39VarArr = (d39[]) spanned.getSpans(0, charSequenceArr[0].length(), d39.class);
            if (d39VarArr != null && d39VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (d39 d39Var : d39VarArr) {
                    if (d39Var != null) {
                        try {
                            zcc zccVar = new zcc();
                            zccVar.offset = spanned.getSpanStart(d39Var);
                            zccVar.length = Math.min(spanned.getSpanEnd(d39Var), charSequenceArr[0].length()) - zccVar.offset;
                            zccVar.collapsed = d39Var.e;
                            arrayList.add(zccVar);
                        } catch (Exception e4) {
                            xc4.g(e4, true);
                        }
                    }
                }
            }
            zo4[] zo4VarArr = (zo4[]) spanned.getSpans(0, charSequenceArr[0].length(), zo4.class);
            if (zo4VarArr != null && zo4VarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (zo4 zo4Var : zo4VarArr) {
                    if (zo4Var != null) {
                        try {
                            kdc kdcVar = new kdc();
                            kdcVar.offset = spanned.getSpanStart(zo4Var);
                            kdcVar.length = Math.min(spanned.getSpanEnd(zo4Var), charSequenceArr[0].length()) - kdcVar.offset;
                            kdc kdcVar2 = zo4Var.b;
                            kdcVar.relative = kdcVar2.relative;
                            kdcVar.short_time = kdcVar2.short_time;
                            kdcVar.long_time = kdcVar2.long_time;
                            kdcVar.long_date = kdcVar2.long_date;
                            kdcVar.short_date = kdcVar2.short_date;
                            kdcVar.day_of_week = kdcVar2.day_of_week;
                            kdcVar.date = kdcVar2.date;
                            arrayList.add(kdcVar);
                        } catch (Exception e5) {
                            xc4.g(e5, true);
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
                        if (!(uRLSpan instanceof fff) && !(uRLSpan instanceof gff) && !(uRLSpan instanceof zo4)) {
                            ydc ydcVar = new ydc();
                            ydcVar.offset = spanned.getSpanStart(uRLSpanArr[i20]);
                            ydcVar.length = Math.min(spanned.getSpanEnd(uRLSpanArr[i20]), charSequenceArr[0].length()) - ydcVar.offset;
                            ydcVar.url = uRLSpanArr[i20].getURL();
                            arrayList.add(ydcVar);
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
                        wcc wccVar2 = (wcc) arrayList.get(i);
                        int i21 = wccVar2.offset;
                        i = (pm.D1(start, end, i21, wccVar2.length + i21) && ((wccVar2 instanceof rdc) || (wccVar2 instanceof edc) || (wccVar2 instanceof ydc) || (wccVar2 instanceof vdc) || (wccVar2 instanceof udc))) ? 0 : i + 1;
                    } else {
                        try {
                            z3 = WalletEngine2.isValidAddress(matcher.group());
                        } catch (Throwable th) {
                            xc4.g(th, true);
                            z3 = false;
                        }
                        if (z3) {
                            vdc vdcVar = new vdc();
                            vdcVar.offset = start;
                            vdcVar.length = end - start;
                            arrayList.add(vdcVar);
                        }
                    }
                }
            }
        }
        if (z2) {
            charSequence6 = m1(m1(m1(charSequence6, X1, arrayList, new ld6((byte) 13)), Y1, arrayList, new ld6((byte) 14)), Z1, arrayList, new ld6((byte) 15));
            if (z) {
                charSequence6 = m1(charSequence6, a2, arrayList, new ld6((byte) 16));
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(0) == '\n' || charSequence6.charAt(0) == ' ')) {
            int i22 = 1;
            charSequence6 = charSequence6.subSequence(1, charSequence6.length());
            int i23 = 0;
            while (i23 < arrayList.size()) {
                wcc wccVar3 = (wcc) arrayList.get(i23);
                int i24 = wccVar3.offset;
                if (i24 == 0) {
                    wccVar3.length -= i22;
                }
                wccVar3.offset = Math.max(0, i24 - 1);
                i23++;
                i22 = 1;
            }
        }
        while (charSequence6.length() > 0 && (charSequence6.charAt(charSequence6.length() - 1) == '\n' || charSequence6.charAt(charSequence6.length() - 1) == ' ')) {
            charSequence6 = charSequence6.subSequence(0, charSequence6.length() - 1);
            for (int i25 = 0; i25 < arrayList.size(); i25++) {
                wcc wccVar4 = (wcc) arrayList.get(i25);
                if (wccVar4.offset + wccVar4.length > charSequence6.length()) {
                    wccVar4.length--;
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
    /* JADX WARN: Type inference failed for: r0v9, types: [org.telegram.tgnet.TLMethod, pae] */
    /* JADX WARN: Type inference failed for: r1v3, types: [mce, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [mce, org.telegram.tgnet.TLMethod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z, boolean z2, boolean z3, int i) {
        ?? mceVar;
        vbe vbeVar;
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
            getMessagesStorage().a.b(new gt6(this, z, i, z4 ? 1 : 0));
            return;
        }
        SharedPreferences sharedPreferences = rd7.w1(this.currentAccount).e4;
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
            ace aceVar = new ace();
            aceVar.hash = q(jq7.d3, this.m0);
            getConnectionsManager().sendRequest(aceVar, new ts6(this, i, b));
            return;
        }
        byte b3 = 2;
        ArrayList[] arrayListArr = this.j0;
        if (i == 2) {
            ?? paeVar = new pae();
            paeVar.hash = q(jq7.d3, arrayListArr[i]);
            vbeVar = paeVar;
        } else {
            if (i == 3) {
                mceVar = new mce();
                mceVar.emoticon = "👋".concat(lw3.c("⭐"));
                mceVar.hash = q(jq7.d3, arrayListArr[i]);
            } else if (i == 7) {
                mceVar = new mce();
                mceVar.emoticon = "📂".concat(lw3.c("⭐"));
                mceVar.hash = q(jq7.d3, arrayListArr[i]);
            } else {
                vbe vbeVar2 = new vbe();
                vbeVar2.hash = q(jq7.d3, arrayListArr[i]);
                vbeVar2.attached = i == 1;
                vbeVar = vbeVar2;
            }
            vbeVar = mceVar;
        }
        getConnectionsManager().sendRequest(vbeVar, new ts6(this, i, b3));
    }

    public final void Z1(jpd jpdVar) {
        if (jpdVar == null || jpdVar.set == null) {
            return;
        }
        byte b = 4;
        getMessagesStorage().a.b(new tq6(this, jpdVar, b));
        if (this.N0) {
            return;
        }
        this.N0 = true;
        getMessagesStorage().a.b(new kt6(this, b));
    }

    public final long a0() {
        long j = 0;
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = this.w0;
            if (i >= arrayListArr[0].size()) {
                return j;
            }
            uzc uzcVar = ((vzc) arrayListArr[0].get(i)).set;
            if (!uzcVar.archived) {
                j = s(j, uzcVar.id);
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
    public final void a1(java.util.ArrayList r21, long r22, int r24, long r25, java.lang.Runnable r27, int r28, yze r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ut6.a1(java.util.ArrayList, long, int, long, java.lang.Runnable, int, yze):void");
    }

    public final boolean a2() {
        boolean[] zArr = this.b1;
        return (zArr[0] && this.R0 == 0 && zArr[1]) || this.k1 || this.l1;
    }

    public final void b(jpd jpdVar) {
        long j = jpdVar.set.id;
        xj6 xj6Var = this.M;
        if (xj6Var.h(j) < 0) {
            String str = jpdVar.set.short_name;
            ConcurrentHashMap concurrentHashMap = this.R;
            if (concurrentHashMap.containsKey(str)) {
                return;
            }
            uzc uzcVar = jpdVar.set;
            int i = uzcVar.masks ? 1 : uzcVar.emojis ? 5 : 0;
            ArrayList[] arrayListArr = this.K;
            arrayListArr[i].add(0, jpdVar);
            xj6Var.k(jpdVar.set.id, jpdVar);
            this.N.k(jpdVar.set.id, jpdVar);
            concurrentHashMap.put(jpdVar.set.short_name, jpdVar);
            xj6 xj6Var2 = new xj6();
            for (int i3 = 0; i3 < jpdVar.documents.size(); i3++) {
                dsb dsbVar = jpdVar.documents.get(i3);
                xj6Var2.k(dsbVar.id, dsbVar);
            }
            for (int i4 = 0; i4 < jpdVar.packs.size(); i4++) {
                tzc tzcVar = jpdVar.packs.get(i4);
                String replace = tzcVar.emoticon.replace("️", "");
                tzcVar.emoticon = replace;
                ArrayList arrayList = (ArrayList) this.h0.get(replace);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.h0.put(tzcVar.emoticon, arrayList);
                }
                for (int i5 = 0; i5 < tzcVar.documents.size(); i5++) {
                    Long l = tzcVar.documents.get(i5);
                    if (this.g0.h(l.longValue()) < 0) {
                        this.g0.k(l.longValue(), tzcVar.emoticon);
                    }
                    dsb dsbVar2 = (dsb) xj6Var2.f(l.longValue());
                    if (dsbVar2 != null) {
                        arrayList.add(dsbVar2);
                    }
                }
            }
            this.b0[i] = t(arrayListArr[i]);
            getNotificationCenter().k(jq7.z0, Integer.valueOf(i), Boolean.TRUE);
            d1(i, false, true);
        }
    }

    public final jpd b0(uzc uzcVar) {
        uzc uzcVar2;
        jpd jpdVar = (jpd) this.M.f(uzcVar.id);
        if (jpdVar == null) {
            jpdVar = (jpd) this.Q.f(uzcVar.id);
            if (jpdVar != null && (uzcVar2 = jpdVar.set) != null) {
                if (uzcVar2.hash != uzcVar.hash) {
                    P0(uzcVar, false);
                }
                return jpdVar;
            }
            P0(uzcVar, true);
        }
        return jpdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1() {
        Throwable th;
        vtb vtbVar;
        SharedPreferences l = op1.l(new StringBuilder("restrictedstatuses_"), this.currentAccount, a.b, 0);
        vtb vtbVar2 = null;
        String string = l.getString("restrictedstatuses", null);
        long j = l.getLong("restrictedstatuses_last_check", 0L);
        byte b = 1;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                vtbVar = (vtb) utb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    this.S1 = vtbVar;
                } catch (Throwable th2) {
                    th = th2;
                    xc4.g(th, true);
                    vtbVar2 = vtbVar;
                    if (vtbVar2 != null) {
                    }
                    pwd pwdVar = new pwd();
                    if (vtbVar2 != null) {
                    }
                    getConnectionsManager().sendRequest(pwdVar, new uq6(this, l, b));
                }
            } catch (Throwable th3) {
                th = th3;
                vtbVar = null;
            }
            vtbVar2 = vtbVar;
        }
        if (vtbVar2 != null || System.currentTimeMillis() - j > 86400000) {
            pwd pwdVar2 = new pwd();
            if (vtbVar2 != null) {
                pwdVar2.hash = vtbVar2.hash;
            }
            getConnectionsManager().sendRequest(pwdVar2, new uq6(this, l, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2(String str, final long j, final long j3, final int i, final int i3, final long j4, boolean z, final w8d w8dVar, final jlb jlbVar, final boolean z2, final a69 a69Var) {
        long j5;
        String str2;
        long j6;
        int i4;
        int i5;
        boolean z3;
        long j7;
        w8d w8dVar2;
        jlb jlbVar2;
        a69 a69Var2;
        String str3;
        int i6;
        boolean z4;
        final int i7;
        final String str4;
        final int i8;
        xod xodVar;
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
        SparseArray[] sparseArrayArr = this.f1;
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
                sparseArrayArr[0].clear();
                sparseArrayArr[1].clear();
                getNotificationCenter().k(jq7.L0, Integer.valueOf(i));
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
            int i9 = jq7.J0;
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
                n57 n57Var = (n57) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(n57Var.j1()), Integer.valueOf(f0()), Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            int i11 = this.i1 + 1;
            this.i1 = i11;
            if (i11 < arrayList.size()) {
                n57 n57Var2 = (n57) arrayList.get(this.i1);
                getNotificationCenter().k(i9, Integer.valueOf(i), Integer.valueOf(n57Var2.j1()), Integer.valueOf(f0()), Long.valueOf(n57.E0(n57Var2.k)), Integer.valueOf(this.i1), Integer.valueOf(l0()), Boolean.valueOf(z2));
                this.j1 = false;
                return;
            }
            if (zArr[0] && j3 == 0 && zArr[1]) {
                this.i1--;
                this.j1 = false;
                return;
            }
            String str5 = this.h1;
            n57 n57Var3 = (n57) b50.g(1, arrayList);
            if (n57.E0(n57Var3.k) != j || zArr[0]) {
                j1 = n57.E0(n57Var3.k) == j3 ? n57Var3.j1() : 0;
                zArr[1] = false;
                j8 = j3;
            } else {
                j1 = n57Var3.j1();
                j8 = j;
            }
            j6 = j8;
            i4 = j1;
            str2 = str5;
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
                    w8dVar2 = w8dVar;
                    jlbVar2 = jlbVar;
                    a69Var2 = a69Var;
                    str3 = str2;
                } else {
                    if (j3 != j5) {
                        r2c n1 = getMessagesController().n1(j3);
                        final ree reeVar = new ree();
                        reeVar.peer = n1;
                        this.R0 = j3;
                        reeVar.limit = i5;
                        reeVar.q = str2;
                        if (w8dVar != null) {
                            reeVar.from_id = rd7.q1(w8dVar);
                        } else if (jlbVar != null) {
                            reeVar.from_id = rd7.o1(jlbVar);
                        }
                        if (j4 != j5) {
                            if (j == getUserConfig().e() || getMessagesController().F2(j6)) {
                                reeVar.saved_peer_id = getMessagesController().n1(j4);
                            } else {
                                reeVar.top_msg_id = (int) j4;
                                reeVar.flags |= 2;
                            }
                        }
                        if (a69Var != null) {
                            reeVar.saved_reaction.add(a69Var.g());
                        }
                        reeVar.filter = new jhc((byte) 2);
                        this.Q0 = getConnectionsManager().sendRequest(reeVar, new RequestDelegate() { // from class: ws6
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject, bvb bvbVar) {
                                final ut6 ut6Var = ut6.this;
                                final long j9 = j3;
                                final ree reeVar2 = reeVar;
                                final long j10 = j;
                                final int i12 = i;
                                final byte b = i3;
                                final long j11 = j4;
                                final w8d w8dVar3 = w8dVar;
                                final jlb jlbVar3 = jlbVar;
                                final boolean z6 = z2;
                                final a69 a69Var3 = a69Var;
                                pm.h3(new Runnable() { // from class: lt6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ut6 ut6Var2 = ut6.this;
                                        int[] iArr2 = ut6Var2.a1;
                                        boolean[] zArr2 = ut6Var2.b1;
                                        long j12 = ut6Var2.R0;
                                        long j13 = j9;
                                        if (j12 == j13) {
                                            ut6Var2.Q0 = 0;
                                            TLObject tLObject2 = tLObject;
                                            ree reeVar3 = reeVar2;
                                            long j14 = j10;
                                            int i13 = i12;
                                            byte b3 = b;
                                            long j15 = j11;
                                            w8d w8dVar4 = w8dVar3;
                                            jlb jlbVar4 = jlbVar3;
                                            boolean z7 = z6;
                                            a69 a69Var4 = a69Var3;
                                            if (tLObject2 == null) {
                                                zArr2[1] = true;
                                                iArr2[1] = 0;
                                                ut6Var2.b2(reeVar3.q, j14, j13, i13, b3, j15, true, w8dVar4, jlbVar4, z7, a69Var4);
                                            } else {
                                                und undVar = (und) tLObject2;
                                                zArr2[1] = undVar.messages.isEmpty();
                                                iArr2[1] = undVar instanceof ynd ? undVar.count : undVar.messages.size();
                                                ut6Var2.b2(reeVar3.q, j14, j13, i13, b3, j15, true, w8dVar4, jlbVar4, z7, a69Var4);
                                            }
                                        }
                                    }
                                });
                            }
                        }, 2);
                        return;
                    }
                    j7 = j;
                    w8dVar2 = w8dVar;
                    jlbVar2 = jlbVar;
                    a69Var2 = a69Var;
                    str3 = str2;
                    this.R0 = j5;
                    zArr[1] = true;
                    iArr[1] = 0;
                }
                final ree reeVar2 = new ree();
                reeVar2.peer = getMessagesController().n1(j6);
                this.W0 = i;
                this.T0 = j7;
                this.X0 = w8dVar2;
                this.Y0 = jlbVar2;
                this.S0 = j4;
                this.U0 = a69Var2;
                reeVar2.limit = 21;
                reeVar2.q = str3 == null ? str3 : "";
                reeVar2.offset_id = i4;
                if (w8dVar2 == null) {
                    reeVar2.from_id = rd7.q1(w8dVar2);
                } else if (jlbVar2 != null) {
                    reeVar2.from_id = rd7.o1(jlbVar2);
                }
                this.k1 = false;
                this.l1 = false;
                i6 = this.V0 + 1;
                this.V0 = i6;
                z4 = j7 != getUserConfig().e();
                if (z4 || a69Var2 == null || !z5) {
                    i7 = i6;
                    str4 = str3;
                } else {
                    this.i1 = 0;
                    this.d1.clear();
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    rd7 messagesController = getMessagesController();
                    long j9 = this.S0;
                    xj6 xj6Var = messagesController.Y4;
                    if (xj6Var != null && (xodVar = (xod) xj6Var.f(j9)) != null) {
                        for (int i12 = 0; i12 < xodVar.tags.size(); i12++) {
                            if (a69Var2.f(xodVar.tags.get(i12).reaction)) {
                                i8 = xodVar.tags.get(i12).count;
                                break;
                            }
                        }
                    }
                    i8 = 0;
                    this.Z0 = TextUtils.isEmpty(reeVar2.q) ? i8 : 0;
                    this.k1 = true;
                    this.l1 = false;
                    hg7 messagesStorage = getMessagesStorage();
                    zpc g = a69Var.g();
                    long j10 = this.S0;
                    ArrayList arrayList2 = this.e1;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    i7 = i6;
                    ujf ujfVar = new ujf() { // from class: xs6
                        @Override // ujf
                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            ArrayList arrayList4 = (ArrayList) obj2;
                            ArrayList arrayList5 = (ArrayList) obj3;
                            ArrayList arrayList6 = (ArrayList) obj4;
                            ut6 ut6Var = ut6.this;
                            if (i7 == ut6Var.V0) {
                                ut6Var.l1 = arrayList3.size() == i8;
                                ut6Var.k1 = false;
                                ut6Var.getMessagesController().o4(arrayList4, true);
                                ut6Var.getMessagesController().h4(arrayList5, true);
                                en.g(ut6Var.currentAccount).d(arrayList6);
                                ut6Var.e1 = arrayList3;
                                ut6Var.o2();
                                ut6Var.getNotificationCenter().k(jq7.J0, Integer.valueOf(i), 0, Integer.valueOf(ut6Var.f0()), Long.valueOf(j), Integer.valueOf(ut6Var.i1), Integer.valueOf(ut6Var.l0()), Boolean.TRUE);
                            }
                        }
                    };
                    kp3 kp3Var = messagesStorage.a;
                    uf7 uf7Var = new uf7(messagesStorage, str3, j10, g, jq7.W4, size, true, ujfVar);
                    str4 = str3;
                    kp3Var.b(uf7Var);
                }
                if (this.S0 != 0) {
                    if (j6 == getUserConfig().e() || getMessagesController().F2(j6)) {
                        reeVar2.saved_peer_id = getMessagesController().n1(this.S0);
                    } else {
                        reeVar2.top_msg_id = (int) this.S0;
                        reeVar2.flags |= 2;
                    }
                }
                if (a69Var != null) {
                    reeVar2.saved_reaction.add(a69Var.g());
                }
                reeVar2.filter = new jhc((byte) 2);
                this.h1 = str4;
                final int i13 = i7;
                final w8d w8dVar3 = w8dVar2;
                final boolean z6 = z4;
                final boolean z7 = z3;
                final long j11 = j6;
                this.P0 = getConnectionsManager().sendRequest(reeVar2, new RequestDelegate() { // from class: ys6
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, bvb bvbVar) {
                        final ArrayList arrayList3 = new ArrayList();
                        final ut6 ut6Var = ut6.this;
                        final ree reeVar3 = reeVar2;
                        boolean z8 = z6;
                        if (bvbVar == null) {
                            und undVar = (und) tLObject;
                            int min = Math.min(undVar.messages.size(), reeVar3.limit - 1);
                            int i14 = 0;
                            while (i14 < min) {
                                boolean z9 = z8;
                                n57 n57Var4 = new n57(ut6Var.currentAccount, undVar.messages.get(i14), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                                if (n57Var4.L2()) {
                                    n57Var4.W2 = true;
                                }
                                n57Var4.a6(str4, !z7);
                                arrayList3.add(n57Var4);
                                i14++;
                                z8 = z9;
                            }
                        }
                        final boolean z10 = z8;
                        final int i15 = i13;
                        final boolean z11 = z2;
                        final long j12 = j11;
                        final long j13 = j;
                        final int i16 = i;
                        final long j14 = j3;
                        final long j15 = j4;
                        final w8d w8dVar4 = w8dVar3;
                        final jlb jlbVar3 = jlbVar;
                        pm.h3(new Runnable() { // from class: gr6
                            @Override // java.lang.Runnable
                            public final void run() {
                                final ut6 ut6Var2 = ut6.this;
                                if (i15 == ut6Var2.V0) {
                                    ut6Var2.P0 = 0;
                                    final boolean z12 = z11;
                                    if (!z12) {
                                        ut6Var2.j1 = false;
                                    }
                                    TLObject tLObject2 = tLObject;
                                    if (tLObject2 != null) {
                                        final und undVar2 = (und) tLObject2;
                                        int i17 = 0;
                                        while (i17 < undVar2.messages.size()) {
                                            a9c a9cVar = undVar2.messages.get(i17);
                                            if ((a9cVar instanceof mgc) || (a9cVar.action instanceof vac)) {
                                                undVar2.messages.remove(i17);
                                                i17--;
                                            }
                                            i17++;
                                        }
                                        ut6Var2.getMessagesStorage().s1(undVar2.users, undVar2.chats, true, true);
                                        ut6Var2.getMessagesController().o4(undVar2.users, false);
                                        ut6Var2.getMessagesController().h4(undVar2.chats, false);
                                        final ree reeVar4 = reeVar3;
                                        final long j16 = j12;
                                        final long j17 = j13;
                                        final int i18 = i16;
                                        final ArrayList arrayList4 = arrayList3;
                                        final boolean z13 = z10;
                                        final long j18 = j14;
                                        final long j19 = j15;
                                        final w8d w8dVar5 = w8dVar4;
                                        final jlb jlbVar4 = jlbVar3;
                                        Runnable runnable = new Runnable() { // from class: as6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long j20;
                                                boolean z14;
                                                ut6 ut6Var3 = ut6.this;
                                                boolean[] zArr2 = ut6Var3.b1;
                                                int[] iArr2 = ut6Var3.a1;
                                                ArrayList arrayList5 = ut6Var3.c1;
                                                SparseArray[] sparseArrayArr2 = ut6Var3.f1;
                                                ArrayList arrayList6 = ut6Var3.d1;
                                                ree reeVar5 = reeVar4;
                                                int i19 = reeVar5.offset_id;
                                                long j21 = j16;
                                                long j22 = j17;
                                                int i20 = i18;
                                                boolean z15 = true;
                                                if (i19 == 0 && j21 == j22) {
                                                    ut6Var3.i1 = 0;
                                                    arrayList6.clear();
                                                    sparseArrayArr2[0].clear();
                                                    sparseArrayArr2[1].clear();
                                                    iArr2[0] = 0;
                                                    j20 = j22;
                                                    ut6Var3.getNotificationCenter().k(jq7.L0, Integer.valueOf(i20));
                                                } else {
                                                    j20 = j22;
                                                }
                                                und undVar3 = undVar2;
                                                int min2 = Math.min(undVar3.messages.size(), reeVar5.limit - 1);
                                                int i21 = 0;
                                                boolean z16 = false;
                                                while (true) {
                                                    z14 = z15;
                                                    if (i21 >= min2) {
                                                        break;
                                                    }
                                                    n57 n57Var5 = (n57) arrayList4.get(i21);
                                                    arrayList6.add(n57Var5);
                                                    int i22 = min2;
                                                    sparseArrayArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(n57Var5.j1(), n57Var5);
                                                    i21++;
                                                    z15 = z14 ? 1 : 0;
                                                    z16 = z15;
                                                    min2 = i22;
                                                    sparseArrayArr2 = sparseArrayArr2;
                                                }
                                                ut6Var3.o2();
                                                zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = undVar3.messages.size() < reeVar5.limit ? z14 ? 1 : 0 : false;
                                                iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((undVar3 instanceof ynd) || (undVar3 instanceof vnd)) ? undVar3.count : undVar3.messages.size();
                                                boolean isEmpty = arrayList6.isEmpty();
                                                int i23 = jq7.J0;
                                                boolean z17 = z12;
                                                if (isEmpty) {
                                                    jq7 notificationCenter = ut6Var3.getNotificationCenter();
                                                    Integer valueOf = Integer.valueOf(i20);
                                                    Integer valueOf2 = Integer.valueOf(ut6Var3.f0());
                                                    Boolean valueOf3 = Boolean.valueOf(z17);
                                                    Object[] objArr = new Object[7];
                                                    objArr[0] = valueOf;
                                                    objArr[z14 ? 1 : 0] = 0;
                                                    objArr[2] = valueOf2;
                                                    objArr[3] = 0L;
                                                    objArr[4] = 0;
                                                    objArr[5] = 0;
                                                    objArr[6] = valueOf3;
                                                    notificationCenter.k(i23, objArr);
                                                } else if (z16) {
                                                    if (ut6Var3.i1 >= arrayList5.size()) {
                                                        ut6Var3.i1 = arrayList5.size() - 1;
                                                    }
                                                    n57 n57Var6 = (n57) arrayList5.get(ut6Var3.i1);
                                                    jq7 notificationCenter2 = ut6Var3.getNotificationCenter();
                                                    Integer valueOf4 = Integer.valueOf(i20);
                                                    Integer valueOf5 = Integer.valueOf(n57Var6.j1());
                                                    Integer valueOf6 = Integer.valueOf(ut6Var3.f0());
                                                    Long valueOf7 = Long.valueOf(n57.E0(n57Var6.k));
                                                    Integer valueOf8 = Integer.valueOf(ut6Var3.i1);
                                                    Integer valueOf9 = Integer.valueOf(ut6Var3.l0());
                                                    Boolean valueOf10 = Boolean.valueOf(z17);
                                                    Object[] objArr2 = new Object[7];
                                                    objArr2[0] = valueOf4;
                                                    objArr2[z14 ? 1 : 0] = valueOf5;
                                                    objArr2[2] = valueOf6;
                                                    objArr2[3] = valueOf7;
                                                    objArr2[4] = valueOf8;
                                                    objArr2[5] = valueOf9;
                                                    objArr2[6] = valueOf10;
                                                    notificationCenter2.k(i23, objArr2);
                                                } else if (z13) {
                                                    jq7 notificationCenter3 = ut6Var3.getNotificationCenter();
                                                    Integer valueOf11 = Integer.valueOf(i20);
                                                    Integer valueOf12 = Integer.valueOf(ut6Var3.f0());
                                                    Long valueOf13 = Long.valueOf(j20);
                                                    Integer valueOf14 = Integer.valueOf(ut6Var3.i1);
                                                    Integer valueOf15 = Integer.valueOf(ut6Var3.l0());
                                                    Object[] objArr3 = new Object[7];
                                                    objArr3[0] = valueOf11;
                                                    objArr3[z14 ? 1 : 0] = 0;
                                                    objArr3[2] = valueOf12;
                                                    objArr3[3] = valueOf13;
                                                    objArr3[4] = valueOf14;
                                                    objArr3[5] = valueOf15;
                                                    objArr3[6] = Boolean.FALSE;
                                                    notificationCenter3.k(i23, objArr3);
                                                }
                                                if (j21 == j20 && zArr2[0]) {
                                                    long j23 = j18;
                                                    if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                        return;
                                                    }
                                                    ut6Var3.b2(ut6Var3.h1, j20, j23, i20, 0, j19, true, w8dVar5, jlbVar4, z17, ut6Var3.U0);
                                                }
                                            }
                                        };
                                        if (z13) {
                                            ut6Var2.a1(arrayList4, j17, 0, ut6Var2.S0, runnable, i18, null);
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
        w8dVar2 = w8dVar;
        jlbVar2 = jlbVar;
        a69Var2 = a69Var;
        str3 = str2;
        final ree reeVar22 = new ree();
        reeVar22.peer = getMessagesController().n1(j6);
        this.W0 = i;
        this.T0 = j7;
        this.X0 = w8dVar2;
        this.Y0 = jlbVar2;
        this.S0 = j4;
        this.U0 = a69Var2;
        reeVar22.limit = 21;
        reeVar22.q = str3 == null ? str3 : "";
        reeVar22.offset_id = i4;
        if (w8dVar2 == null) {
        }
        this.k1 = false;
        this.l1 = false;
        i6 = this.V0 + 1;
        this.V0 = i6;
        if (j7 != getUserConfig().e()) {
        }
        if (z4) {
        }
        i7 = i6;
        str4 = str3;
        if (this.S0 != 0) {
        }
        if (a69Var != null) {
        }
        reeVar22.filter = new jhc((byte) 2);
        this.h1 = str4;
        final int i132 = i7;
        final w8d w8dVar32 = w8dVar2;
        final boolean z62 = z4;
        final boolean z72 = z3;
        final long j112 = j6;
        this.P0 = getConnectionsManager().sendRequest(reeVar22, new RequestDelegate() { // from class: ys6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                final ArrayList arrayList3 = new ArrayList();
                final ut6 ut6Var = ut6.this;
                final ree reeVar3 = reeVar22;
                boolean z8 = z62;
                if (bvbVar == null) {
                    und undVar = (und) tLObject;
                    int min = Math.min(undVar.messages.size(), reeVar3.limit - 1);
                    int i14 = 0;
                    while (i14 < min) {
                        boolean z9 = z8;
                        n57 n57Var4 = new n57(ut6Var.currentAccount, undVar.messages.get(i14), null, null, null, null, null, true, true, 0L, false, false, z9, 0);
                        if (n57Var4.L2()) {
                            n57Var4.W2 = true;
                        }
                        n57Var4.a6(str4, !z72);
                        arrayList3.add(n57Var4);
                        i14++;
                        z8 = z9;
                    }
                }
                final boolean z10 = z8;
                final int i15 = i132;
                final boolean z11 = z2;
                final long j12 = j112;
                final long j13 = j;
                final int i16 = i;
                final long j14 = j3;
                final long j15 = j4;
                final w8d w8dVar4 = w8dVar32;
                final jlb jlbVar3 = jlbVar;
                pm.h3(new Runnable() { // from class: gr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        final ut6 ut6Var2 = ut6.this;
                        if (i15 == ut6Var2.V0) {
                            ut6Var2.P0 = 0;
                            final boolean z12 = z11;
                            if (!z12) {
                                ut6Var2.j1 = false;
                            }
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 != null) {
                                final und undVar2 = (und) tLObject2;
                                int i17 = 0;
                                while (i17 < undVar2.messages.size()) {
                                    a9c a9cVar = undVar2.messages.get(i17);
                                    if ((a9cVar instanceof mgc) || (a9cVar.action instanceof vac)) {
                                        undVar2.messages.remove(i17);
                                        i17--;
                                    }
                                    i17++;
                                }
                                ut6Var2.getMessagesStorage().s1(undVar2.users, undVar2.chats, true, true);
                                ut6Var2.getMessagesController().o4(undVar2.users, false);
                                ut6Var2.getMessagesController().h4(undVar2.chats, false);
                                final ree reeVar4 = reeVar3;
                                final long j16 = j12;
                                final long j17 = j13;
                                final int i18 = i16;
                                final ArrayList arrayList4 = arrayList3;
                                final boolean z13 = z10;
                                final long j18 = j14;
                                final long j19 = j15;
                                final w8d w8dVar5 = w8dVar4;
                                final jlb jlbVar4 = jlbVar3;
                                Runnable runnable = new Runnable() { // from class: as6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j20;
                                        boolean z14;
                                        ut6 ut6Var3 = ut6.this;
                                        boolean[] zArr2 = ut6Var3.b1;
                                        int[] iArr2 = ut6Var3.a1;
                                        ArrayList arrayList5 = ut6Var3.c1;
                                        SparseArray[] sparseArrayArr2 = ut6Var3.f1;
                                        ArrayList arrayList6 = ut6Var3.d1;
                                        ree reeVar5 = reeVar4;
                                        int i19 = reeVar5.offset_id;
                                        long j21 = j16;
                                        long j22 = j17;
                                        int i20 = i18;
                                        boolean z15 = true;
                                        if (i19 == 0 && j21 == j22) {
                                            ut6Var3.i1 = 0;
                                            arrayList6.clear();
                                            sparseArrayArr2[0].clear();
                                            sparseArrayArr2[1].clear();
                                            iArr2[0] = 0;
                                            j20 = j22;
                                            ut6Var3.getNotificationCenter().k(jq7.L0, Integer.valueOf(i20));
                                        } else {
                                            j20 = j22;
                                        }
                                        und undVar3 = undVar2;
                                        int min2 = Math.min(undVar3.messages.size(), reeVar5.limit - 1);
                                        int i21 = 0;
                                        boolean z16 = false;
                                        while (true) {
                                            z14 = z15;
                                            if (i21 >= min2) {
                                                break;
                                            }
                                            n57 n57Var5 = (n57) arrayList4.get(i21);
                                            arrayList6.add(n57Var5);
                                            int i22 = min2;
                                            sparseArrayArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0].put(n57Var5.j1(), n57Var5);
                                            i21++;
                                            z15 = z14 ? 1 : 0;
                                            z16 = z15;
                                            min2 = i22;
                                            sparseArrayArr2 = sparseArrayArr2;
                                        }
                                        ut6Var3.o2();
                                        zArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = undVar3.messages.size() < reeVar5.limit ? z14 ? 1 : 0 : false;
                                        iArr2[j21 == j20 ? (char) 0 : z14 ? 1 : 0] = ((undVar3 instanceof ynd) || (undVar3 instanceof vnd)) ? undVar3.count : undVar3.messages.size();
                                        boolean isEmpty = arrayList6.isEmpty();
                                        int i23 = jq7.J0;
                                        boolean z17 = z12;
                                        if (isEmpty) {
                                            jq7 notificationCenter = ut6Var3.getNotificationCenter();
                                            Integer valueOf = Integer.valueOf(i20);
                                            Integer valueOf2 = Integer.valueOf(ut6Var3.f0());
                                            Boolean valueOf3 = Boolean.valueOf(z17);
                                            Object[] objArr = new Object[7];
                                            objArr[0] = valueOf;
                                            objArr[z14 ? 1 : 0] = 0;
                                            objArr[2] = valueOf2;
                                            objArr[3] = 0L;
                                            objArr[4] = 0;
                                            objArr[5] = 0;
                                            objArr[6] = valueOf3;
                                            notificationCenter.k(i23, objArr);
                                        } else if (z16) {
                                            if (ut6Var3.i1 >= arrayList5.size()) {
                                                ut6Var3.i1 = arrayList5.size() - 1;
                                            }
                                            n57 n57Var6 = (n57) arrayList5.get(ut6Var3.i1);
                                            jq7 notificationCenter2 = ut6Var3.getNotificationCenter();
                                            Integer valueOf4 = Integer.valueOf(i20);
                                            Integer valueOf5 = Integer.valueOf(n57Var6.j1());
                                            Integer valueOf6 = Integer.valueOf(ut6Var3.f0());
                                            Long valueOf7 = Long.valueOf(n57.E0(n57Var6.k));
                                            Integer valueOf8 = Integer.valueOf(ut6Var3.i1);
                                            Integer valueOf9 = Integer.valueOf(ut6Var3.l0());
                                            Boolean valueOf10 = Boolean.valueOf(z17);
                                            Object[] objArr2 = new Object[7];
                                            objArr2[0] = valueOf4;
                                            objArr2[z14 ? 1 : 0] = valueOf5;
                                            objArr2[2] = valueOf6;
                                            objArr2[3] = valueOf7;
                                            objArr2[4] = valueOf8;
                                            objArr2[5] = valueOf9;
                                            objArr2[6] = valueOf10;
                                            notificationCenter2.k(i23, objArr2);
                                        } else if (z13) {
                                            jq7 notificationCenter3 = ut6Var3.getNotificationCenter();
                                            Integer valueOf11 = Integer.valueOf(i20);
                                            Integer valueOf12 = Integer.valueOf(ut6Var3.f0());
                                            Long valueOf13 = Long.valueOf(j20);
                                            Integer valueOf14 = Integer.valueOf(ut6Var3.i1);
                                            Integer valueOf15 = Integer.valueOf(ut6Var3.l0());
                                            Object[] objArr3 = new Object[7];
                                            objArr3[0] = valueOf11;
                                            objArr3[z14 ? 1 : 0] = 0;
                                            objArr3[2] = valueOf12;
                                            objArr3[3] = valueOf13;
                                            objArr3[4] = valueOf14;
                                            objArr3[5] = valueOf15;
                                            objArr3[6] = Boolean.FALSE;
                                            notificationCenter3.k(i23, objArr3);
                                        }
                                        if (j21 == j20 && zArr2[0]) {
                                            long j23 = j18;
                                            if (j23 == 0 || zArr2[z14 ? 1 : 0]) {
                                                return;
                                            }
                                            ut6Var3.b2(ut6Var3.h1, j20, j23, i20, 0, j19, true, w8dVar5, jlbVar4, z17, ut6Var3.U0);
                                        }
                                    }
                                };
                                if (z13) {
                                    ut6Var2.a1(arrayList4, j17, 0, ut6Var2.S0, runnable, i18, null);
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

    public final void c(dsb dsbVar, int i, boolean z) {
        if (dsbVar == null) {
            return;
        }
        byte b = 0;
        int i3 = 0;
        while (true) {
            int size = this.m0.size();
            ArrayList arrayList = this.m0;
            if (i3 >= size) {
                arrayList.add(0, dsbVar);
                break;
            }
            dsb dsbVar2 = (dsb) arrayList.get(i3);
            if (dsbVar2.id == dsbVar.id) {
                this.m0.remove(i3);
                this.m0.add(0, dsbVar2);
                break;
            }
            i3++;
        }
        if ((this.m0.size() > getMessagesController().r4.l1.f() && !yhf.h(this.currentAccount).p()) || this.m0.size() > getMessagesController().r4.m1.f()) {
            getMessagesStorage().a.b(new wq6(this, (dsb) vd4.o(1, this.m0), b));
            if (z) {
                pm.h3(new rw5(dsbVar, (byte) 29));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(dsbVar);
        B1(0, arrayList2, true, i, false);
    }

    public final void c1(boolean z) {
        if (this.N1) {
            return;
        }
        if (!this.O1 || z) {
            SharedPreferences l = op1.l(new StringBuilder("saved_reactions_"), this.currentAccount, a.b, 0);
            this.K1.clear();
            this.K1.addAll(X0(l));
            this.N1 = true;
            this.O1 = true;
            y9e y9eVar = new y9e();
            y9eVar.hash = l.getLong("hash", 0L);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(y9eVar, new uq6(this, l, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(boolean z, String str, xjf xjfVar) {
        vee veeVar;
        if (z) {
            tee teeVar = new tee();
            teeVar.q = str;
            veeVar = teeVar;
        } else {
            vee veeVar2 = new vee();
            veeVar2.q = str;
            veeVar = veeVar2;
        }
        getConnectionsManager().sendRequestTyped(veeVar, new mc((byte) 0), new sw4(xjfVar, (byte) 2));
    }

    public final void d(int i, Object obj, dsb dsbVar, int i3, boolean z) {
        ArrayList[] arrayListArr;
        int i4;
        byte b = 0;
        if (i != 3) {
            if (n57.H4(dsbVar) || n57.W2(dsbVar, true)) {
                int i5 = 0;
                while (true) {
                    arrayListArr = this.j0;
                    if (i5 < arrayListArr[i].size()) {
                        dsb dsbVar2 = (dsb) arrayListArr[i].get(i5);
                        if (dsbVar2.id == dsbVar.id) {
                            arrayListArr[i].remove(i5);
                            if (!z) {
                                arrayListArr[i].add(0, dsbVar2);
                            }
                        } else {
                            i5++;
                        }
                    } else if (!z) {
                        arrayListArr[i].add(0, dsbVar);
                    }
                }
                int i6 = jq7.Y4;
                if (i == 2) {
                    if (z) {
                        jq7.e().k(i6, 0, dsbVar, 4);
                    } else {
                        jq7.e().k(i6, 0, dsbVar, Integer.valueOf(arrayListArr[i].size() > getMessagesController().c3 ? 6 : 5));
                    }
                    g9e g9eVar = new g9e();
                    izb izbVar = new izb(b);
                    g9eVar.id = izbVar;
                    izbVar.id = dsbVar.id;
                    izbVar.access_hash = dsbVar.access_hash;
                    byte[] bArr = dsbVar.file_reference;
                    izbVar.file_reference = bArr;
                    if (bArr == null) {
                        izbVar.file_reference = new byte[0];
                    }
                    g9eVar.unfave = z;
                    getConnectionsManager().sendRequest(g9eVar, new y95(this, obj, g9eVar, (byte) 14));
                    i4 = getMessagesController().c3;
                } else {
                    if (i == 0 && z) {
                        jq7.e().k(i6, 0, dsbVar, 3);
                        qee qeeVar = new qee();
                        izb izbVar2 = new izb(b);
                        qeeVar.id = izbVar2;
                        izbVar2.id = dsbVar.id;
                        izbVar2.access_hash = dsbVar.access_hash;
                        byte[] bArr2 = dsbVar.file_reference;
                        izbVar2.file_reference = bArr2;
                        if (bArr2 == null) {
                            izbVar2.file_reference = new byte[0];
                        }
                        qeeVar.unsave = true;
                        getConnectionsManager().sendRequest(qeeVar, new y95(this, obj, qeeVar, (byte) 15));
                    }
                    i4 = getMessagesController().b3;
                }
                if (arrayListArr[i].size() > i4 || z) {
                    getMessagesStorage().a.b(new oc4((Object) this, i, (Object) (z ? dsbVar : (dsb) vd4.o(1, arrayListArr[i])), (byte) 8));
                }
                if (!z) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dsbVar);
                    B1(i, arrayList, false, i3, false);
                }
                if (i == 2 || (i == 0 && z)) {
                    getNotificationCenter().k(jq7.Z0, Boolean.FALSE, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d1(int i, boolean z, boolean z2) {
        e1(i, z, z2, false, null);
    }

    public final st6 d2(boolean z, String str, String str2, xjf xjfVar, boolean z2) {
        st6 st6Var = new st6(str, str2, z);
        tt6 tt6Var = (tt6) this.W1.get(st6Var);
        if (tt6Var == null || (tt6Var.b != null && z2)) {
            HashMap hashMap = this.V1;
            if (!hashMap.containsKey(st6Var)) {
                hashMap.put(st6Var, 0);
                e0(this.currentAccount).X(new String[]{str}, str2, true, new zu((Object) this, (Object) st6Var, (Object) tt6Var, (Object) xjfVar, (byte) 15), false);
                return st6Var;
            }
        }
        if (tt6Var != null) {
            xjfVar.a(tt6Var.a);
            return st6Var;
        }
        xjfVar.a(new ArrayList());
        return st6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1(int i, boolean z, boolean z2, boolean z3, xjf xjfVar) {
        long j;
        abe abeVar;
        boolean[] zArr = this.Z;
        if (zArr[i]) {
            if (z3) {
                this.Y[i] = new ms1(this, i, z2, xjfVar);
                return;
            } else {
                if (xjfVar != null) {
                    xjfVar.a(null);
                    return;
                }
                return;
            }
        }
        byte b = 6;
        ArrayList[] arrayListArr = this.w0;
        if (i == 3) {
            if (arrayListArr[0].isEmpty() || !getMessagesController().r3) {
                if (xjfVar != null) {
                    xjfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i == 6) {
            if (arrayListArr[1].isEmpty() || !getMessagesController().r3) {
                if (xjfVar != null) {
                    xjfVar.a(null);
                    return;
                }
                return;
            }
        } else if (i != 4) {
            G0(i, z);
        }
        zArr[i] = true;
        if (z) {
            getMessagesStorage().a.b(new x65((Object) this, i, (Object) xjfVar, (byte) 8));
            return;
        }
        if (i == 3 || i == 6) {
            char c = i != 6 ? (char) 0 : (char) 1;
            dld dldVar = new dld();
            dldVar.hash2 = this.t0[c];
            int size = arrayListArr[c].size();
            for (int i3 = 0; i3 < size; i3++) {
                dldVar.sets.add(((vzc) arrayListArr[c].get(i3)).set);
            }
            u1(i, dldVar, new xo0(xjfVar, b));
            return;
        }
        if (i == 4) {
            lce lceVar = new lce();
            lceVar.stickerset = new c5c();
            getConnectionsManager().sendRequest(lceVar, new gc7((Object) this, i, (Object) xjfVar, (byte) 9));
            return;
        }
        long[] jArr = this.b0;
        if (i == 0) {
            k9e k9eVar = new k9e();
            j = z2 ? 0L : jArr[i];
            k9eVar.hash = j;
            abeVar = k9eVar;
        } else if (i == 5) {
            jae jaeVar = new jae();
            j = z2 ? 0L : jArr[i];
            jaeVar.hash = j;
            abeVar = jaeVar;
        } else {
            abe abeVar2 = new abe();
            j = z2 ? 0L : jArr[i];
            abeVar2.hash = j;
            abeVar = abeVar2;
        }
        getConnectionsManager().sendRequest(abeVar, new bi((Object) this, i, (Object) xjfVar, j, (byte) 3));
    }

    public final void e2(String str) {
        rd7.w1(this.currentAccount).e4.edit().putString("reaction_on_double_tap", str).apply();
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
                getMessagesStorage().a.b(new ss6(this, str, z, (byte) 0));
                return;
            }
            lce lceVar = new lce();
            if (Objects.equals(getUserConfig().f0, str)) {
                lceVar.stickerset = new l5c();
            } else if (z) {
                d5c d5cVar = new d5c();
                d5cVar.emoticon = str;
                lceVar.stickerset = d5cVar;
            } else {
                m5c m5cVar = new m5c();
                m5cVar.short_name = str;
                lceVar.stickerset = m5cVar;
            }
            getConnectionsManager().sendRequest(lceVar, new oj1((Object) this, (Object) str, z, (byte) 6));
        }
    }

    public final void f2(float f, float f3, long j, long j3) {
        pt6 V = V(j, j3);
        if (V != null) {
            if (Math.abs(V.d - f) >= 0.001f || Math.abs(V.e - f3) >= 0.001f) {
                V.d = f;
                V.e = f3;
                a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
            }
        }
    }

    public final void g0(final int i, final int i3, final long j, final long j3, boolean z) {
        if (z || pth.B(j)) {
            getMessagesStorage().a.b(new Runnable() { // from class: es6
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    SQLiteCursor queryFinalized;
                    int i4;
                    int i5;
                    long j4;
                    ut6 ut6Var;
                    int i6 = i3;
                    long j5 = j3;
                    ut6 ut6Var2 = ut6.this;
                    long j6 = j;
                    byte b = i;
                    try {
                        if (j5 != 0) {
                            SQLiteDatabase sQLiteDatabase = ut6Var2.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT count, old FROM media_counts_topics WHERE uid = " + j6 + " AND topic_id = " + j5 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = ut6Var2.getMessagesStorage().b;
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
                        if (i4 == -1 && pth.B(j6)) {
                            SQLiteCursor queryFinalized2 = ut6Var2.getMessagesStorage().b.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j6 + " AND type = " + ((int) b) + " LIMIT 1", new Object[0]);
                            if (queryFinalized2.next()) {
                                i4 = queryFinalized2.intValue(0);
                            }
                            int i7 = i4;
                            queryFinalized2.dispose();
                            if (i7 != -1) {
                                j4 = j5;
                                ut6Var2.M1(b, i7, j6, j4);
                                ut6Var = ut6Var2;
                            } else {
                                j4 = j5;
                                ut6Var = ut6Var2;
                            }
                            i4 = i7;
                        } else {
                            j4 = j5;
                            ut6Var = ut6Var2;
                        }
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        pm.h3(new rr6(ut6Var, j6, true, i4, b, i5, j4, i6));
                    } catch (Exception e3) {
                        e = e3;
                        xc4.g(e, z2);
                    }
                }
            });
            return;
        }
        gce gceVar = new gce();
        if (i == 0) {
            gceVar.filters.add(new ohc());
        } else if (i == 1) {
            gceVar.filters.add(new khc());
        } else if (i == 2) {
            gceVar.filters.add(new rhc());
        } else if (i == 3) {
            gceVar.filters.add(new shc());
        } else if (i == 4) {
            gceVar.filters.add(new mhc());
        } else if (i == 5) {
            gceVar.filters.add(new lhc());
        } else if (i == 8) {
            gceVar.filters.add(new qhc());
        }
        if (j3 != 0) {
            if (j == getUserConfig().e()) {
                gceVar.saved_peer_id = getMessagesController().n1(j3);
            } else {
                gceVar.top_msg_id = (int) j3;
                gceVar.flags |= 1;
            }
        }
        gceVar.peer = getMessagesController().n1(j);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(gceVar, new RequestDelegate() { // from class: xq6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    pm.h3(new rr6(ut6.this, j, false, ((zod) vector.objects.get(0)).count, i, 0, j3, i3));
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
        getNotificationCenter().k(z ? jq7.C0 : jq7.B0, new Object[0]);
        L1(z, arrayListArr2[z ? 1 : 0], arrayListArr[z ? 1 : 0], this.u0[z ? 1 : 0], jArr[z ? 1 : 0], this.v0);
        if (z2) {
            getConnectionsManager().sendRequest(new jde(), new gf1((byte) 2));
        }
    }

    public final void g2(vf0 vf0Var, String str, String str2, String str3) {
        m5c m5cVar = new m5c();
        m5cVar.short_name = str;
        e0(this.currentAccount).n0(m5cVar, 0, false, false, new rq6(str2, vf0Var, str3));
    }

    public final void h0(long j, int i, long j3) {
        getMessagesStorage().a.b(new h50((ih0) this, j3, j, i, (byte) 3));
    }

    public final void h1(long j) {
        if (this.y0[0].contains(Long.valueOf(j))) {
            ArrayList[] arrayListArr = this.z0;
            if (arrayListArr[0].contains(Long.valueOf(j))) {
                return;
            }
            arrayListArr[0].add(Long.valueOf(j));
            jde jdeVar = new jde();
            jdeVar.id.add(Long.valueOf(j));
            byte b = 2;
            getConnectionsManager().sendRequest(jdeVar, new gf1(b));
            pm.i3(new ur6(this, j, b), 1000L);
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
        pt6 V = V(j, j3);
        if (V == null || V.c == z) {
            return;
        }
        V.c = z;
        a.b.getSharedPreferences("2voicedrafts_" + this.currentAccount, 0).edit().putString(Objects.hash(Long.valueOf(j), Long.valueOf(j3)) + "", V.toString()).apply();
    }

    public final Integer j0(boolean z) {
        kkd kkdVar;
        ArrayList<apc> arrayList;
        double d;
        int i;
        double d3;
        wq8 wq8Var;
        vq8 vq8Var;
        vq8 vq8Var2;
        double d4;
        int i3;
        wq8 wq8Var2;
        vq8 vq8Var3;
        if ((z && (!vj0.h().j() || vj0.h().e == null)) || (kkdVar = this.H) == null) {
            return null;
        }
        ArrayList<apc> arrayList2 = kkdVar.period_options;
        int size = arrayList2.size();
        int i4 = 0;
        double d5 = 0.0d;
        boolean z2 = false;
        int i5 = 0;
        while (i5 < size) {
            apc apcVar = arrayList2.get(i5);
            i5++;
            apc apcVar2 = apcVar;
            if (!z) {
                vq8Var2 = null;
                if (apcVar2.months == 1) {
                    if (i21.b()) {
                    }
                    d4 = apcVar2.amount;
                    i3 = apcVar2.months;
                    d5 = d4 / i3;
                    z2 = true;
                }
            } else if (apcVar2.current) {
                vq8Var2 = null;
                if (Objects.equals(apcVar2.transaction.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1"), vj0.h().e)) {
                    if (!i21.b() || (wq8Var2 = vj0.l) == null) {
                        d4 = apcVar2.amount;
                        i3 = apcVar2.months;
                    } else {
                        ArrayList arrayList3 = wq8Var2.h;
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                vq8Var3 = vq8Var2;
                                break;
                            }
                            Object obj = arrayList3.get(i6);
                            i6++;
                            vq8Var3 = (vq8) obj;
                            String str = ((uq8) vq8Var3.b.a.get(0)).d;
                            int i7 = apcVar2.months;
                            if (i7 != 12) {
                                Locale locale = Locale.ROOT;
                                if (str.equals("P" + i7 + "M")) {
                                    break;
                                }
                            } else if (str.equals("P1Y")) {
                                break;
                            }
                        }
                        if (vq8Var3 == null) {
                            d4 = apcVar2.amount;
                            i3 = apcVar2.months;
                        } else {
                            d4 = ((uq8) vq8Var3.b.a.get(0)).b;
                            i3 = apcVar2.months;
                        }
                    }
                    d5 = d4 / i3;
                    z2 = true;
                }
            }
        }
        ArrayList<apc> arrayList4 = this.H.period_options;
        int size3 = arrayList4.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size3) {
            apc apcVar3 = arrayList4.get(i9);
            i9++;
            apc apcVar4 = apcVar3;
            if (z2 && apcVar4.months == 12) {
                if (i21.b() || (wq8Var = vj0.l) == null) {
                    arrayList = arrayList4;
                    d = apcVar4.amount;
                    i = apcVar4.months;
                } else {
                    ArrayList arrayList5 = wq8Var.h;
                    int size4 = arrayList5.size();
                    int i10 = i4;
                    while (true) {
                        if (i10 >= size4) {
                            arrayList = arrayList4;
                            vq8Var = null;
                            break;
                        }
                        Object obj2 = arrayList5.get(i10);
                        i10++;
                        vq8Var = (vq8) obj2;
                        String str2 = ((uq8) vq8Var.b.a.get(i4)).d;
                        int i11 = apcVar4.months;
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
                    if (vq8Var == null) {
                        d3 = apcVar4.amount / apcVar4.months;
                        i4 = 0;
                        i8 = (int) ((1.0d - (d3 / d5)) * 100.0d);
                    } else {
                        i4 = 0;
                        d = ((uq8) vq8Var.b.a.get(0)).b;
                        i = apcVar4.months;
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
            arrayList2.add(0, new ssb());
        }
        return arrayList2;
    }

    public final void k1(long j, boolean z, boolean z2) {
        int i = z ? 5 : z2 ? 1 : 0;
        ArrayList u0 = u0(i);
        if (u0 != null) {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                if (((jpd) u0.get(i3)).set.id == j) {
                    jpd jpdVar = (jpd) u0.get(i3);
                    u0.remove(i3);
                    u0.add(0, jpdVar);
                    getNotificationCenter().k(jq7.z0, Integer.valueOf(i), Boolean.FALSE);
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
    public final void k2(final Context context, final TLObject tLObject, final dsb dsbVar, final int i, final e eVar, final FrameLayout frameLayout, final boolean z, boolean z2, final Runnable runnable, boolean z3) {
        uzc uzcVar;
        uzc uzcVar2;
        jpd jpdVar;
        jpd jpdVar2;
        int i3;
        int i4;
        ArrayList[] arrayListArr;
        jpd jpdVar3;
        int i5;
        boolean z4 = tLObject instanceof jpd;
        xj6 xj6Var = this.M;
        if (z4) {
            jpdVar2 = (jpd) tLObject;
            uzcVar = jpdVar2.set;
        } else {
            if (!(tLObject instanceof vzc)) {
                nw1.c(tLObject.getClass(), "Invalid type of the given stickerSetObject: ");
                return;
            }
            uzcVar = ((vzc) tLObject).set;
            if (i == 2) {
                uzcVar2 = uzcVar;
                jpdVar = null;
                i3 = !uzcVar2.masks ? 1 : uzcVar2.emojis ? 5 : 0;
                uzcVar2.archived = i != 1;
                i4 = 0;
                while (true) {
                    arrayListArr = this.K;
                    if (i4 < arrayListArr[i3].size()) {
                        jpdVar3 = jpdVar;
                        i5 = 0;
                        break;
                    }
                    jpd jpdVar4 = (jpd) arrayListArr[i3].get(i4);
                    jpdVar3 = jpdVar;
                    if (jpdVar4.set.id == uzcVar2.id) {
                        arrayListArr[i3].remove(i4);
                        if (i == 2) {
                            jpdVar4.set.title = uzcVar2.title;
                            arrayListArr[i3].add(0, jpdVar4);
                        } else if (z3) {
                            xj6Var.l(jpdVar4.set.id);
                            this.N.l(jpdVar4.set.id);
                            this.R.remove(jpdVar4.set.short_name);
                        }
                        i5 = i4;
                    } else {
                        i4++;
                        jpdVar = jpdVar3;
                    }
                }
                long t = t(arrayListArr[i3]);
                this.b0[i3] = t;
                int i6 = i3;
                O1(i6, this.c0[i3], t, arrayListArr[i3]);
                final int i7 = i6;
                xj6 xj6Var2 = this.X;
                if (i != 2) {
                    Runnable runnable2 = (Runnable) xj6Var2.f(uzcVar2.id);
                    if (runnable2 != null) {
                        runnable2.run();
                    } else {
                        l2(context, i, eVar, frameLayout, z, tLObject, uzcVar2, dsbVar, i7, z2);
                    }
                } else if (!z2 || eVar == null) {
                    l2(context, i, eVar, frameLayout, z, tLObject, uzcVar2, dsbVar, i7, false);
                } else {
                    f1b f1bVar = new f1b(context, tLObject, 1, i, dsbVar, eVar.getResourceProvider());
                    final boolean[] zArr = new boolean[1];
                    j1(uzcVar2.id, true);
                    u31 u31Var = new u31(null, context, false);
                    final int i8 = i5;
                    final uzc uzcVar3 = uzcVar2;
                    final jpd jpdVar5 = jpdVar3;
                    u31Var.b = new Runnable() { // from class: it6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ut6 ut6Var = ut6.this;
                            long[] jArr = ut6Var.b0;
                            ArrayList[] arrayListArr2 = ut6Var.K;
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            uzc uzcVar4 = uzcVar3;
                            ut6Var.j1(uzcVar4.id, false);
                            uzcVar4.archived = false;
                            byte b = i7;
                            ArrayList arrayList = arrayListArr2[b];
                            int i9 = i8;
                            jpd jpdVar6 = jpdVar5;
                            arrayList.add(i9, jpdVar6);
                            ut6Var.M.k(uzcVar4.id, jpdVar6);
                            ut6Var.N.k(uzcVar4.id, jpdVar6);
                            String str = uzcVar4.short_name;
                            if (str != null) {
                                ut6Var.R.put(str.toLowerCase(), jpdVar6);
                            }
                            ut6Var.X.l(uzcVar4.id);
                            long t2 = ut6.t(arrayListArr2[b]);
                            jArr[b] = t2;
                            ut6Var.O1(b, ut6Var.c0[b], t2, arrayListArr2[b]);
                            Runnable runnable3 = runnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            ut6Var.getNotificationCenter().k(jq7.z0, Integer.valueOf(b), Boolean.TRUE);
                        }
                    };
                    Runnable runnable3 = new Runnable() { // from class: jt6
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            zArr2[0] = true;
                            ut6.this.l2(context, i, eVar, frameLayout, z, tLObject, uzcVar3, dsbVar, i7, false);
                        }
                    };
                    i7 = i7;
                    u31Var.c = runnable3;
                    f1bVar.setButton(u31Var);
                    xj6Var2.k(uzcVar3.id, new ht6(u31Var, (byte) 1));
                    if (frameLayout != null) {
                        w31.f(frameLayout, f1bVar, 2750).j();
                    } else {
                        w31.g(eVar, f1bVar, 2750).j();
                    }
                }
                getNotificationCenter().k(jq7.z0, Integer.valueOf(i7), Boolean.TRUE);
            }
            jpdVar2 = (jpd) xj6Var.f(uzcVar.id);
            if (jpdVar2 == null) {
                return;
            }
        }
        jpdVar = jpdVar2;
        uzcVar2 = uzcVar;
        if (!uzcVar2.masks) {
        }
        uzcVar2.archived = i != 1;
        i4 = 0;
        while (true) {
            arrayListArr = this.K;
            if (i4 < arrayListArr[i3].size()) {
            }
            i4++;
            jpdVar = jpdVar3;
        }
        long t2 = t(arrayListArr[i3]);
        this.b0[i3] = t2;
        int i62 = i3;
        O1(i62, this.c0[i3], t2, arrayListArr[i3]);
        final int i72 = i62;
        xj6 xj6Var22 = this.X;
        if (i != 2) {
        }
        getNotificationCenter().k(jq7.z0, Integer.valueOf(i72), Boolean.TRUE);
    }

    public final SharedPreferences l() {
        if (this.v1 == null) {
            SharedPreferences l = op1.l(new StringBuilder("ai_chat_styles"), this.currentAccount, a.b, 0);
            this.v1 = l;
            for (Map.Entry<String, ?> entry : l.getAll().entrySet()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w((String) entry.getValue()));
                    pxb a = pxb.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                    if (a != null) {
                        this.u1.k(Utilities.B(entry.getKey()).longValue(), a);
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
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

    public final void l1(String str, dsb dsbVar, boolean z) {
        this.d0.remove(str);
        im9 im9Var = this.D0;
        ArrayList arrayList = im9Var.e;
        boolean z2 = true;
        if (z) {
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    z2 = false;
                    break;
                } else {
                    if (((hm9) arrayList.get(i)).d && str.equals(((hm9) arrayList.get(i)).b)) {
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
                    if (((hm9) arrayList.get(i3)).d && str.equals(((hm9) arrayList.get(i3)).b)) {
                        ((hm9) arrayList.get(i3)).d = false;
                        ((hm9) arrayList.get(i3)).a = dsbVar;
                        break;
                    }
                    i3++;
                }
            }
            if (z2) {
                im9Var.h();
            }
        }
        if (z2) {
            jq7.f(im9Var.c).k(jq7.n5, new Object[0]);
        }
    }

    public final void l2(final Context context, int i, final e eVar, final FrameLayout frameLayout, final boolean z, final TLObject tLObject, final uzc uzcVar, final dsb dsbVar, final int i3, final boolean z2) {
        k5c k5cVar = new k5c();
        k5cVar.access_hash = uzcVar.access_hash;
        long j = uzcVar.id;
        k5cVar.id = j;
        if (i == 0) {
            j1(j, true);
            jge jgeVar = new jge();
            jgeVar.stickerset = k5cVar;
            getConnectionsManager().sendRequest(jgeVar, new RequestDelegate() { // from class: zr6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject2, bvb bvbVar) {
                    pm.h3(new oc4(ut6.this, uzcVar, i3, (byte) 7));
                }
            });
            return;
        }
        bde bdeVar = new bde();
        bdeVar.stickerset = k5cVar;
        bdeVar.archived = i == 1;
        i1(uzcVar.id, true);
        getConnectionsManager().sendRequest(bdeVar, new RequestDelegate() { // from class: yr6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject2, final bvb bvbVar) {
                final ut6 ut6Var = ut6.this;
                final uzc uzcVar2 = uzcVar;
                final e eVar2 = eVar;
                final boolean z3 = z;
                final byte b = i3;
                final boolean z4 = z2;
                final FrameLayout frameLayout2 = frameLayout;
                final Context context2 = context;
                final TLObject tLObject3 = tLObject;
                final dsb dsbVar2 = dsbVar;
                pm.h3(new Runnable() { // from class: hs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ut6 ut6Var2 = ut6.this;
                        xj6 xj6Var = ut6Var2.X;
                        uzc uzcVar3 = uzcVar2;
                        xj6Var.l(uzcVar3.id);
                        TLObject tLObject4 = tLObject2;
                        boolean z5 = tLObject4 instanceof lpd;
                        e eVar3 = eVar2;
                        byte b3 = b;
                        if (z5) {
                            ut6Var2.E1(eVar3, z3, b3, (lpd) tLObject4);
                        }
                        ut6Var2.e1(b3, false, false, true, new rs6(ut6Var2, uzcVar3, (byte) 1));
                        if (bvbVar == null && z4) {
                            FrameLayout frameLayout3 = frameLayout2;
                            Context context3 = context2;
                            TLObject tLObject5 = tLObject3;
                            dsb dsbVar3 = dsbVar2;
                            if (frameLayout3 != null) {
                                w31.f(frameLayout3, new f1b(context3, tLObject5, 1, 2, dsbVar3, eVar3.getResourceProvider()), 1500).j();
                            } else if (eVar3 != null) {
                                w31.g(eVar3, new f1b(context3, tLObject5, 1, 2, dsbVar3, eVar3.getResourceProvider()), 1500).j();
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
        jlb O0;
        w8d b22;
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
                        for (aia aiaVar : fia.l(a.b, 10)) {
                            if (aiaVar.b.startsWith(str + "_")) {
                                arrayList.add(aiaVar.b);
                            }
                        }
                    }
                }
                if (i == i2) {
                    arrayList.add("bdid_" + j);
                }
                fia.p(a.b, arrayList);
                if (Build.VERSION.SDK_INT >= 30) {
                    d7a.f(a.b.getSystemService(d7a.l())).removeLongLivedShortcuts(arrayList);
                    return;
                }
                return;
            }
            w8d w8dVar = null;
            if (pth.B(j)) {
                eub c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j)));
                if (c1 == null) {
                    return;
                } else {
                    b22 = getMessagesController().b2(Long.valueOf(c1.user_id));
                }
            } else {
                if (!pth.D(j)) {
                    if (pth.y(j)) {
                        O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (w8dVar == null) {
                            m = i == 0 ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : i == i2 ? w8dVar.first_name : "";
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
            w8dVar = b22;
            O0 = null;
            if (w8dVar == null) {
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
            xc4.g(e, true);
        }
    }

    public final ArrayList n(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        xj6 xj6Var = new xj6();
        for (int i = 0; i < arrayList2.size(); i++) {
            w8d w8dVar = (w8d) arrayList2.get(i);
            xj6Var.k(w8dVar.id, w8dVar);
        }
        xj6 xj6Var2 = new xj6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            jlb jlbVar = (jlb) arrayList3.get(i3);
            xj6Var2.k(jlbVar.id, jlbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        if (!z2) {
            pm.h3(new wr6((Object) this, (Serializable) arrayList2, z, (Object) arrayList3, (Object) arrayList, (Serializable) arrayList4, (Object) xj6Var, (Object) xj6Var2, (byte) 0));
            return null;
        }
        pm.h3(new hi((Object) this, (Object) arrayList2, z, (Object) arrayList3, (byte) 24));
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            a9c a9cVar = (a9c) arrayList.get(i5);
            if ((n57.s1(a9cVar) instanceof kec) || (n57.s1(a9cVar) instanceof zec)) {
                i4++;
            }
            xj6 xj6Var3 = xj6Var2;
            int i6 = i4;
            arrayList4.add(new n57(this.currentAccount, a9cVar, xj6Var, xj6Var3, false, i6 < 30));
            i5++;
            xj6Var2 = xj6Var3;
            i4 = i6;
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jpd n0(final a5c a5cVar, final Integer num, final boolean z, boolean z2, final xjf xjfVar) {
        jpd jpdVar;
        String str;
        if (a5cVar != null) {
            boolean z3 = a5cVar instanceof k5c;
            if (z3) {
                long j = a5cVar.id;
                xj6 xj6Var = this.M;
                if (xj6Var.d(j)) {
                    jpdVar = (jpd) xj6Var.f(a5cVar.id);
                    if (jpdVar != null) {
                        if (!z2 && xjfVar != null) {
                            xjfVar.a(jpdVar);
                        }
                        return jpdVar;
                    }
                    final String z0 = z0(a5cVar);
                    HashSet hashSet = this.M0;
                    if (xjfVar != null || !hashSet.contains(z0)) {
                        hashSet.add(z0);
                        if (z3) {
                            final byte b = 0;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: ks6
                                public final /* synthetic */ ut6 b;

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
                                    jpd jpdVar2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final jpd jpdVar3;
                                    int intValue;
                                    jpd jpdVar4;
                                    final jpd jpdVar5;
                                    int intValue2;
                                    byte b3 = b;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b3) {
                                        case 0:
                                            final ut6 ut6Var = this.b;
                                            final a5c a5cVar2 = a5cVar;
                                            try {
                                                sQLiteCursor = ut6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(a5cVar2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    jpdVar2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                jpdVar2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                jpdVar2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        jpdVar2 = jpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        jpdVar2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            xc4.g(th, true);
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
                                                            jpdVar3 = null;
                                                            final byte b4 = 0;
                                                            final String str2 = z0;
                                                            final xjf xjfVar2 = xjfVar;
                                                            final boolean z4 = z;
                                                            pm.h3(new Runnable() { // from class: ct6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b5 = b4;
                                                                    a5c a5cVar3 = a5cVar2;
                                                                    boolean z5 = z4;
                                                                    final xjf xjfVar3 = xjfVar2;
                                                                    final String str3 = str2;
                                                                    jpd jpdVar6 = jpdVar3;
                                                                    final ut6 ut6Var2 = ut6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            HashSet hashSet2 = ut6Var2.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z5) {
                                                                                    ut6Var2.Q(a5cVar3, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar;
                                                                                            uzc uzcVar2;
                                                                                            byte b8 = b6;
                                                                                            xjf xjfVar4 = xjfVar3;
                                                                                            String str4 = str3;
                                                                                            ut6 ut6Var3 = ut6Var2;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar3 != null) {
                                                                                    xjfVar3.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar = jpdVar6.set;
                                                                                if (uzcVar != null) {
                                                                                    ut6Var2.M.k(uzcVar.id, jpdVar6);
                                                                                    ut6Var2.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var2.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = ut6Var2.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z5) {
                                                                                    ut6Var2.Q(a5cVar3, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b7;
                                                                                            xjf xjfVar4 = xjfVar3;
                                                                                            String str4 = str3;
                                                                                            ut6 ut6Var3 = ut6Var2;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar3 != null) {
                                                                                    xjfVar3.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar2 = jpdVar6.set;
                                                                                if (uzcVar2 != null) {
                                                                                    ut6Var2.M.k(uzcVar2.id, jpdVar6);
                                                                                    ut6Var2.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var2.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    jpdVar2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            jpdVar3 = jpdVar2;
                                            final byte b42 = 0;
                                            final String str22 = z0;
                                            final xjf xjfVar22 = xjfVar;
                                            final boolean z42 = z;
                                            pm.h3(new Runnable() { // from class: ct6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5 = b42;
                                                    a5c a5cVar3 = a5cVar2;
                                                    boolean z5 = z42;
                                                    final xjf xjfVar3 = xjfVar22;
                                                    final String str3 = str22;
                                                    jpd jpdVar6 = jpdVar3;
                                                    final ut6 ut6Var2 = ut6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5) {
                                                        case 0:
                                                            HashSet hashSet2 = ut6Var2.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z5) {
                                                                    ut6Var2.Q(a5cVar3, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b6;
                                                                            xjf xjfVar4 = xjfVar3;
                                                                            String str4 = str3;
                                                                            ut6 ut6Var3 = ut6Var2;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar3 != null) {
                                                                    xjfVar3.a(jpdVar6);
                                                                }
                                                                uzc uzcVar = jpdVar6.set;
                                                                if (uzcVar != null) {
                                                                    ut6Var2.M.k(uzcVar.id, jpdVar6);
                                                                    ut6Var2.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var2.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = ut6Var2.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z5) {
                                                                    ut6Var2.Q(a5cVar3, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b7;
                                                                            xjf xjfVar4 = xjfVar3;
                                                                            String str4 = str3;
                                                                            ut6 ut6Var3 = ut6Var2;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar3 != null) {
                                                                    xjfVar3.a(jpdVar6);
                                                                }
                                                                uzc uzcVar2 = jpdVar6.set;
                                                                if (uzcVar2 != null) {
                                                                    ut6Var2.M.k(uzcVar2.id, jpdVar6);
                                                                    ut6Var2.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var2.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final ut6 ut6Var2 = this.b;
                                            final a5c a5cVar3 = a5cVar;
                                            try {
                                                sQLiteCursor2 = ut6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", a5cVar3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    jpdVar4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                jpdVar4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                jpdVar4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        jpdVar4 = jpd.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                xc4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        jpdVar4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            jpdVar5 = null;
                                                            final byte b5 = 1;
                                                            final String str3 = z0;
                                                            final xjf xjfVar3 = xjfVar;
                                                            final boolean z5 = z;
                                                            pm.h3(new Runnable() { // from class: ct6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    a5c a5cVar32 = a5cVar3;
                                                                    boolean z52 = z5;
                                                                    final xjf xjfVar32 = xjfVar3;
                                                                    final String str32 = str3;
                                                                    jpd jpdVar6 = jpdVar5;
                                                                    final ut6 ut6Var22 = ut6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            HashSet hashSet2 = ut6Var22.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z52) {
                                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b6;
                                                                                            xjf xjfVar4 = xjfVar32;
                                                                                            String str4 = str32;
                                                                                            ut6 ut6Var3 = ut6Var22;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar32 != null) {
                                                                                    xjfVar32.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar = jpdVar6.set;
                                                                                if (uzcVar != null) {
                                                                                    ut6Var22.M.k(uzcVar.id, jpdVar6);
                                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = ut6Var22.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z52) {
                                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b7;
                                                                                            xjf xjfVar4 = xjfVar32;
                                                                                            String str4 = str32;
                                                                                            ut6 ut6Var3 = ut6Var22;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar32 != null) {
                                                                                    xjfVar32.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar2 = jpdVar6.set;
                                                                                if (uzcVar2 != null) {
                                                                                    ut6Var22.M.k(uzcVar2.id, jpdVar6);
                                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    jpdVar4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            jpdVar5 = jpdVar4;
                                            final byte b52 = 1;
                                            final String str32 = z0;
                                            final xjf xjfVar32 = xjfVar;
                                            final boolean z52 = z;
                                            pm.h3(new Runnable() { // from class: ct6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b52;
                                                    a5c a5cVar32 = a5cVar3;
                                                    boolean z522 = z52;
                                                    final xjf xjfVar322 = xjfVar32;
                                                    final String str322 = str32;
                                                    jpd jpdVar6 = jpdVar5;
                                                    final ut6 ut6Var22 = ut6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = ut6Var22.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z522) {
                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b6;
                                                                            xjf xjfVar4 = xjfVar322;
                                                                            String str4 = str322;
                                                                            ut6 ut6Var3 = ut6Var22;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar322 != null) {
                                                                    xjfVar322.a(jpdVar6);
                                                                }
                                                                uzc uzcVar = jpdVar6.set;
                                                                if (uzcVar != null) {
                                                                    ut6Var22.M.k(uzcVar.id, jpdVar6);
                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = ut6Var22.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z522) {
                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b7;
                                                                            xjf xjfVar4 = xjfVar322;
                                                                            String str4 = str322;
                                                                            ut6 ut6Var3 = ut6Var22;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar322 != null) {
                                                                    xjfVar322.a(jpdVar6);
                                                                }
                                                                uzc uzcVar2 = jpdVar6.set;
                                                                if (uzcVar2 != null) {
                                                                    ut6Var22.M.k(uzcVar2.id, jpdVar6);
                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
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
                        if (a5cVar instanceof m5c) {
                            final byte b3 = 1;
                            getMessagesStorage().a.b(new Runnable(this) { // from class: ks6
                                public final /* synthetic */ ut6 b;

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
                                    jpd jpdVar2;
                                    SQLiteCursor sQLiteCursor;
                                    SQLiteCursor sQLiteCursor2;
                                    final jpd jpdVar3;
                                    int intValue;
                                    jpd jpdVar4;
                                    final jpd jpdVar5;
                                    int intValue2;
                                    byte b32 = b3;
                                    NativeByteBuffer nativeByteBuffer = null;
                                    Integer num2 = num;
                                    switch (b32) {
                                        case 0:
                                            final ut6 ut6Var = this.b;
                                            final a5c a5cVar2 = a5cVar;
                                            try {
                                                sQLiteCursor = ut6Var.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE id = ? LIMIT 1", Long.valueOf(a5cVar2.id));
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    jpdVar2 = null;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                jpdVar2 = null;
                                                sQLiteCursor = null;
                                            }
                                            if (!sQLiteCursor.next() || sQLiteCursor.isNull(0)) {
                                                jpdVar2 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                                if (byteBufferValue != null) {
                                                    try {
                                                        jpdVar2 = jpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        jpdVar2 = null;
                                                    }
                                                    try {
                                                        intValue = sQLiteCursor.intValue(1);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        nativeByteBuffer = byteBufferValue;
                                                        try {
                                                            xc4.g(th, true);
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
                                                            jpdVar3 = null;
                                                            final byte b42 = 0;
                                                            final String str22 = z0;
                                                            final xjf xjfVar22 = xjfVar;
                                                            final boolean z42 = z;
                                                            pm.h3(new Runnable() { // from class: ct6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b42;
                                                                    a5c a5cVar32 = a5cVar2;
                                                                    boolean z522 = z42;
                                                                    final xjf xjfVar322 = xjfVar22;
                                                                    final String str322 = str22;
                                                                    jpd jpdVar6 = jpdVar3;
                                                                    final ut6 ut6Var22 = ut6Var;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = ut6Var22.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b6;
                                                                                            xjf xjfVar4 = xjfVar322;
                                                                                            String str4 = str322;
                                                                                            ut6 ut6Var3 = ut6Var22;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar322 != null) {
                                                                                    xjfVar322.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar = jpdVar6.set;
                                                                                if (uzcVar != null) {
                                                                                    ut6Var22.M.k(uzcVar.id, jpdVar6);
                                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = ut6Var22.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b7;
                                                                                            xjf xjfVar4 = xjfVar322;
                                                                                            String str4 = str322;
                                                                                            ut6 ut6Var3 = ut6Var22;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar322 != null) {
                                                                                    xjfVar322.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar2 = jpdVar6.set;
                                                                                if (uzcVar2 != null) {
                                                                                    ut6Var22.M.k(uzcVar2.id, jpdVar6);
                                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    jpdVar2 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor.dispose();
                                            jpdVar3 = jpdVar2;
                                            final byte b422 = 0;
                                            final String str222 = z0;
                                            final xjf xjfVar222 = xjfVar;
                                            final boolean z422 = z;
                                            pm.h3(new Runnable() { // from class: ct6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b522 = b422;
                                                    a5c a5cVar32 = a5cVar2;
                                                    boolean z522 = z422;
                                                    final xjf xjfVar322 = xjfVar222;
                                                    final String str322 = str222;
                                                    jpd jpdVar6 = jpdVar3;
                                                    final ut6 ut6Var22 = ut6Var;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b522) {
                                                        case 0:
                                                            HashSet hashSet2 = ut6Var22.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z522) {
                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b6;
                                                                            xjf xjfVar4 = xjfVar322;
                                                                            String str4 = str322;
                                                                            ut6 ut6Var3 = ut6Var22;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar322 != null) {
                                                                    xjfVar322.a(jpdVar6);
                                                                }
                                                                uzc uzcVar = jpdVar6.set;
                                                                if (uzcVar != null) {
                                                                    ut6Var22.M.k(uzcVar.id, jpdVar6);
                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = ut6Var22.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z522) {
                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b7;
                                                                            xjf xjfVar4 = xjfVar322;
                                                                            String str4 = str322;
                                                                            ut6 ut6Var3 = ut6Var22;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar322 != null) {
                                                                    xjfVar322.a(jpdVar6);
                                                                }
                                                                uzc uzcVar2 = jpdVar6.set;
                                                                if (uzcVar2 != null) {
                                                                    ut6Var22.M.k(uzcVar2.id, jpdVar6);
                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                break;
                                                            }
                                                    }
                                                }
                                            });
                                            return;
                                        default:
                                            final ut6 ut6Var2 = this.b;
                                            final a5c a5cVar3 = a5cVar;
                                            try {
                                                sQLiteCursor2 = ut6Var2.getMessagesStorage().b.queryFinalized("SELECT data, hash FROM stickersets2 WHERE short_name = ? LIMIT 1", a5cVar3.short_name.toLowerCase());
                                                try {
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    jpdVar4 = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                jpdVar4 = null;
                                                sQLiteCursor2 = null;
                                            }
                                            if (!sQLiteCursor2.next() || sQLiteCursor2.isNull(0)) {
                                                jpdVar4 = null;
                                            } else {
                                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                                if (byteBufferValue2 != null) {
                                                    try {
                                                        jpdVar4 = jpd.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        try {
                                                            intValue2 = sQLiteCursor2.intValue(1);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            nativeByteBuffer = byteBufferValue2;
                                                            try {
                                                                xc4.g(th, true);
                                                                if (nativeByteBuffer != null) {
                                                                    nativeByteBuffer.reuse();
                                                                    break;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        jpdVar4 = null;
                                                    }
                                                    if (num2 != null && num2.intValue() != 0) {
                                                        if (num2.intValue() != intValue2) {
                                                            byteBufferValue2.reuse();
                                                            sQLiteCursor2.dispose();
                                                            jpdVar5 = null;
                                                            final byte b52 = 1;
                                                            final String str32 = z0;
                                                            final xjf xjfVar32 = xjfVar;
                                                            final boolean z52 = z;
                                                            pm.h3(new Runnable() { // from class: ct6
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b522 = b52;
                                                                    a5c a5cVar32 = a5cVar3;
                                                                    boolean z522 = z52;
                                                                    final xjf xjfVar322 = xjfVar32;
                                                                    final String str322 = str32;
                                                                    jpd jpdVar6 = jpdVar5;
                                                                    final ut6 ut6Var22 = ut6Var2;
                                                                    final byte b6 = 1;
                                                                    final byte b7 = 0;
                                                                    switch (b522) {
                                                                        case 0:
                                                                            HashSet hashSet2 = ut6Var22.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b6;
                                                                                            xjf xjfVar4 = xjfVar322;
                                                                                            String str4 = str322;
                                                                                            ut6 ut6Var3 = ut6Var22;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar322 != null) {
                                                                                    xjfVar322.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar = jpdVar6.set;
                                                                                if (uzcVar != null) {
                                                                                    ut6Var22.M.k(uzcVar.id, jpdVar6);
                                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            HashSet hashSet3 = ut6Var22.M0;
                                                                            if (jpdVar6 == null) {
                                                                                if (!z522) {
                                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                                        @Override // qjf
                                                                                        public final void a(Object obj, Object obj2) {
                                                                                            uzc uzcVar2;
                                                                                            uzc uzcVar22;
                                                                                            byte b8 = b7;
                                                                                            xjf xjfVar4 = xjfVar322;
                                                                                            String str4 = str322;
                                                                                            ut6 ut6Var3 = ut6Var22;
                                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                                            switch (b8) {
                                                                                                case 0:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                default:
                                                                                                    ut6Var3.M0.remove(str4);
                                                                                                    if (xjfVar4 != null) {
                                                                                                        xjfVar4.a(jpdVar7);
                                                                                                    }
                                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                                if (xjfVar322 != null) {
                                                                                    xjfVar322.a(jpdVar6);
                                                                                }
                                                                                uzc uzcVar2 = jpdVar6.set;
                                                                                if (uzcVar2 != null) {
                                                                                    ut6Var22.M.k(uzcVar2.id, jpdVar6);
                                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                                }
                                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    jpdVar4 = null;
                                                }
                                                nativeByteBuffer = byteBufferValue2;
                                            }
                                            if (nativeByteBuffer != null) {
                                                nativeByteBuffer.reuse();
                                            }
                                            sQLiteCursor2.dispose();
                                            jpdVar5 = jpdVar4;
                                            final byte b522 = 1;
                                            final String str322 = z0;
                                            final xjf xjfVar322 = xjfVar;
                                            final boolean z522 = z;
                                            pm.h3(new Runnable() { // from class: ct6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b5222 = b522;
                                                    a5c a5cVar32 = a5cVar3;
                                                    boolean z5222 = z522;
                                                    final xjf xjfVar3222 = xjfVar322;
                                                    final String str3222 = str322;
                                                    jpd jpdVar6 = jpdVar5;
                                                    final ut6 ut6Var22 = ut6Var2;
                                                    final byte b6 = 1;
                                                    final byte b7 = 0;
                                                    switch (b5222) {
                                                        case 0:
                                                            HashSet hashSet2 = ut6Var22.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z5222) {
                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b6;
                                                                            xjf xjfVar4 = xjfVar3222;
                                                                            String str4 = str3222;
                                                                            ut6 ut6Var3 = ut6Var22;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar3222 != null) {
                                                                    xjfVar3222.a(jpdVar6);
                                                                }
                                                                uzc uzcVar = jpdVar6.set;
                                                                if (uzcVar != null) {
                                                                    ut6Var22.M.k(uzcVar.id, jpdVar6);
                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
                                                                break;
                                                            }
                                                        default:
                                                            HashSet hashSet3 = ut6Var22.M0;
                                                            if (jpdVar6 == null) {
                                                                if (!z5222) {
                                                                    ut6Var22.Q(a5cVar32, new qjf() { // from class: cr6
                                                                        @Override // qjf
                                                                        public final void a(Object obj, Object obj2) {
                                                                            uzc uzcVar2;
                                                                            uzc uzcVar22;
                                                                            byte b8 = b7;
                                                                            xjf xjfVar4 = xjfVar3222;
                                                                            String str4 = str3222;
                                                                            ut6 ut6Var3 = ut6Var22;
                                                                            jpd jpdVar7 = (jpd) obj2;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar2 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar2.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    ut6Var3.M0.remove(str4);
                                                                                    if (xjfVar4 != null) {
                                                                                        xjfVar4.a(jpdVar7);
                                                                                    }
                                                                                    if (jpdVar7 != null && (uzcVar22 = jpdVar7.set) != null) {
                                                                                        ut6Var3.M.k(uzcVar22.id, jpdVar7);
                                                                                        ut6Var3.R.put(jpdVar7.set.short_name.toLowerCase(), jpdVar7);
                                                                                        ut6Var3.Z1(jpdVar7);
                                                                                        ut6Var3.getNotificationCenter().k(67, Long.valueOf(jpdVar7.set.id), jpdVar7);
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
                                                                if (xjfVar3222 != null) {
                                                                    xjfVar3222.a(jpdVar6);
                                                                }
                                                                uzc uzcVar2 = jpdVar6.set;
                                                                if (uzcVar2 != null) {
                                                                    ut6Var22.M.k(uzcVar2.id, jpdVar6);
                                                                    ut6Var22.R.put(jpdVar6.set.short_name.toLowerCase(), jpdVar6);
                                                                }
                                                                ut6Var22.getNotificationCenter().k(67, Long.valueOf(jpdVar6.set.id), jpdVar6);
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
                        Q(a5cVar, new pv0((Object) this, z0, (Object) xjfVar, (Object) a5cVar, (byte) 12));
                        return null;
                    }
                }
            }
            if ((a5cVar instanceof m5c) && (str = a5cVar.short_name) != null) {
                String lowerCase = str.toLowerCase();
                ConcurrentHashMap concurrentHashMap = this.R;
                if (concurrentHashMap.containsKey(lowerCase)) {
                    jpdVar = (jpd) concurrentHashMap.get(a5cVar.short_name.toLowerCase());
                    if (jpdVar != null) {
                    }
                }
            }
            if ((!(a5cVar instanceof g5c) || (jpdVar = this.S) == null) && (!(a5cVar instanceof f5c) || (jpdVar = this.T) == null)) {
                jpdVar = null;
            }
            if (jpdVar != null) {
            }
        }
        return null;
    }

    public final void n1() {
        ArrayList arrayList = this.h;
        if (arrayList == null || this.y || !a3i.e(8200) || this.currentAccount != yhf.w0) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int min = Math.min(arrayList2.size(), 10);
        for (int i = 0; i < min; i++) {
            tfb tfbVar = (tfb) arrayList2.get(i);
            o1(vo5.b(tfbVar.activate_animation), 0);
            o1(vo5.b(tfbVar.appear_animation), 0);
        }
        for (int i3 = 0; i3 < min; i3++) {
            o1(vo5.b(((tfb) arrayList2.get(i3)).effect_animation), 0);
        }
    }

    public final void n2(long j, i2d i2dVar) {
        igb igbVar = (igb) this.B1.get(i2dVar.bot_id + "_" + j);
        if (igbVar != null) {
            igbVar.commands = i2dVar.commands;
            getNotificationCenter().k(jq7.F0, igbVar, 0);
        }
        getMessagesStorage().a.b(new vd6((Object) this, (Object) i2dVar, j, (byte) 3));
    }

    public final void o(ArrayList arrayList, xj6 xj6Var, ArrayList arrayList2, ArrayList arrayList3, long j, boolean z) {
        xj6 xj6Var2 = new xj6();
        for (int i = 0; i < arrayList2.size(); i++) {
            w8d w8dVar = (w8d) arrayList2.get(i);
            xj6Var2.k(w8dVar.id, w8dVar);
        }
        xj6 xj6Var3 = new xj6();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            jlb jlbVar = (jlb) arrayList3.get(i3);
            xj6Var3.k(jlbVar.id, jlbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList4.add(new n57(this.currentAccount, (a9c) arrayList.get(i4), xj6Var2, xj6Var3, false, false));
        }
        pm.h3(new wt0(this, arrayList2, z, arrayList3, arrayList4, xj6Var, j));
    }

    public final jpd o0(a5c a5cVar, boolean z) {
        return n0(a5cVar, null, z, false, null);
    }

    public final void o1(vo5 vo5Var, int i) {
        getFileLoader().Y(vo5Var, null, null, i, 11);
    }

    public final void o2() {
        n57 n57Var;
        ArrayList arrayList = this.c1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.d1;
            n57 n57Var2 = null;
            if (i >= arrayList3.size()) {
                break;
            }
            n57 n57Var3 = (n57) arrayList3.get(i);
            if ((!n57Var3.L2() || n57Var3.W2) && !hashSet.contains(Integer.valueOf(n57Var3.j1()))) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (((n57) arrayList2.get(i3)).j1() == n57Var3.j1()) {
                        n57Var2 = (n57) arrayList2.get(i3);
                        break;
                    }
                    i3++;
                }
                if (n57Var2 != null) {
                    n57Var3.O(n57Var2);
                    n57Var3.z0 = n57Var2.z0;
                    n57Var3.y0 = n57Var2.y0;
                }
                n57Var3.p2 = true;
                arrayList.add(n57Var3);
                hashSet.add(Integer.valueOf(n57Var3.j1()));
            }
            i++;
        }
        for (int i4 = 0; i4 < this.e1.size(); i4++) {
            n57 n57Var4 = (n57) this.e1.get(i4);
            if (!hashSet.contains(Integer.valueOf(n57Var4.j1()))) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList2.size()) {
                        n57Var = null;
                        break;
                    } else {
                        if (((n57) arrayList2.get(i5)).j1() == n57Var4.j1()) {
                            n57Var = (n57) arrayList2.get(i5);
                            break;
                        }
                        i5++;
                    }
                }
                if (n57Var != null) {
                    n57Var4.O(n57Var);
                    n57Var4.z0 = n57Var.z0;
                    n57Var4.y0 = n57Var.y0;
                }
                n57Var4.p2 = true;
                arrayList.add(n57Var4);
                hashSet.add(Integer.valueOf(n57Var4.j1()));
            }
        }
    }

    public final void p() {
        int h = fia.h(a.b) - 2;
        if (h <= 0) {
            h = 5;
        }
        ArrayList arrayList = new ArrayList();
        if (yda.q.length() <= 0) {
            for (int i = 0; i < this.m1.size(); i++) {
                arrayList.add((z1d) this.m1.get(i));
                if (arrayList.size() == h - 2) {
                    break;
                }
            }
        }
        Utilities.e.b(new pq6((Object) this, Build.VERSION.SDK_INT >= 30, (Object) arrayList, (byte) 0));
    }

    public final jpd p0(String str) {
        return (jpd) this.U.get(str);
    }

    public final void p2(String str) {
        HashMap hashMap = this.d0;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, new jm9(str, this.currentAccount));
        im9 im9Var = this.D0;
        im9Var.getClass();
        hm9 hm9Var = new hm9();
        hm9Var.b = str;
        int i = im9Var.d;
        im9Var.d = i + 1;
        hm9Var.c = i;
        hm9Var.d = true;
        im9Var.e.add(hm9Var);
    }

    public final jpd q0(long j) {
        return (jpd) this.M.f(j);
    }

    public final void q1() {
        ArrayList[] arrayListArr = this.j0;
        if (arrayListArr[3].isEmpty()) {
            return;
        }
        ArrayList arrayList = arrayListArr[3];
        this.C0 = (dsb) arrayList.get(Utilities.b.nextInt(arrayList.size()));
        getFileLoader().Y(vo5.b(this.C0), this.C0, null, 0, 1);
    }

    public final void q2(a9c a9cVar) {
        r2(a9cVar, false);
    }

    public final long r(ArrayList arrayList, boolean z) {
        long j = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                uzc uzcVar = ((vzc) arrayList.get(i)).set;
                if (!uzcVar.archived) {
                    j = s(j, uzcVar.id);
                    if (this.y0[z ? 1 : 0].contains(Long.valueOf(uzcVar.id))) {
                        j = s(j, 1L);
                    }
                }
            }
        }
        return j;
    }

    public final jpd r0(String str) {
        if (str == null) {
            return null;
        }
        return (jpd) this.R.get(str.toLowerCase());
    }

    public final void r1() {
        boolean z = this.G0;
        ArrayList arrayList = this.F0;
        if (!z && arrayList.isEmpty()) {
            mce mceVar = new mce();
            mceVar.emoticon = lw3.c("⭐").concat(lw3.c("⭐"));
            mceVar.hash = 0L;
            this.G0 = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(mceVar, new qq6(this, (byte) 4));
            return;
        }
        int i = 0;
        while (i < Math.min(arrayList.size(), 3)) {
            dsb dsbVar = (dsb) arrayList.get(i == 2 ? arrayList.size() - 1 : i);
            if (n57.k4(dsbVar)) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                imageReceiver.b0(vo5.b(dsbVar), null, null, "webp", null, 1);
                uo5.z().J(imageReceiver, null);
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.C1 = false;
                imageReceiver2.Z(vo5.d(n57.K1(dsbVar), dsbVar), null, null, null, "tgs", null, 1);
                uo5.z().J(imageReceiver2, null);
            }
            i++;
        }
    }

    public final void r2(a9c a9cVar, boolean z) {
        if (a9cVar != null) {
            dsb J0 = n57.J0(a9cVar);
            String str = null;
            if (J0 != null) {
                int i = 0;
                while (true) {
                    if (i >= J0.attributes.size()) {
                        break;
                    }
                    esb esbVar = J0.attributes.get(i);
                    if (esbVar instanceof msb) {
                        a5c a5cVar = esbVar.stickerset;
                        if (!(a5cVar instanceof j5c)) {
                            str = a5cVar.short_name;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            jpd jpdVar = (jpd) this.R.get(str);
            if (jpdVar == null) {
                if (z) {
                    pm.h3(new yh6(this, a9cVar, str, (byte) 13));
                    return;
                } else {
                    s2(a9cVar, str);
                    return;
                }
            }
            int size = jpdVar.documents.size();
            for (int i3 = 0; i3 < size; i3++) {
                dsb dsbVar = jpdVar.documents.get(i3);
                if (dsbVar.id == J0.id && dsbVar.dc_id == J0.dc_id) {
                    a9cVar.stickerVerified = 1;
                    return;
                }
            }
        }
    }

    public final void s1(vzc vzcVar) {
        uzc uzcVar;
        qnc y;
        if (vzcVar == null || (uzcVar = vzcVar.set) == null || (y = sc4.y(uzcVar.thumbs, 90, false, null, false)) == null) {
            return;
        }
        dsb dsbVar = vzcVar.cover;
        if (dsbVar == null) {
            if (vzcVar.covers.isEmpty()) {
                return;
            } else {
                dsbVar = vzcVar.covers.get(0);
            }
        }
        vo5 k = vo5.k(y, dsbVar, vzcVar.set.thumb_version);
        if (k != null) {
            getFileLoader().Y(k, vzcVar, k.p == 1 ? "tgs" : "webp", 3, 1);
        }
    }

    public final void s2(a9c a9cVar, String str) {
        HashMap hashMap = this.e0;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(a9cVar);
        lce lceVar = new lce();
        lceVar.stickerset = n57.o1(a9cVar);
        getConnectionsManager().sendRequest(lceVar, new lr6(this, str, (byte) 0));
    }

    public final String t0(long j) {
        jpd jpdVar = (jpd) this.M.f(j);
        if (jpdVar != null) {
            return jpdVar.set.short_name;
        }
        xj6[] xj6VarArr = this.x0;
        vzc vzcVar = (vzc) xj6VarArr[0].f(j);
        if (vzcVar != null) {
            return vzcVar.set.short_name;
        }
        vzc vzcVar2 = (vzc) xj6VarArr[1].f(j);
        if (vzcVar2 != null) {
            return vzcVar2.set.short_name;
        }
        return null;
    }

    public final void t1(jpd jpdVar) {
        uzc uzcVar;
        qnc y;
        ArrayList<dsb> arrayList;
        vo5 k;
        if (jpdVar == null || (uzcVar = jpdVar.set) == null || (y = sc4.y(uzcVar.thumbs, 90, false, null, false)) == null || (arrayList = jpdVar.documents) == null || arrayList.isEmpty() || (k = vo5.k(y, arrayList.get(0), jpdVar.set.thumb_version)) == null) {
            return;
        }
        getFileLoader().Y(k, jpdVar, k.p == 1 ? "tgs" : "webp", 3, 1);
    }

    public final ArrayList u0(int i) {
        ArrayList[] arrayListArr = this.K;
        return i == 3 ? arrayListArr[2] : arrayListArr[i];
    }

    public final void u1(int i, dld dldVar, Runnable runnable) {
        final xj6 xj6Var;
        final dld dldVar2;
        final int i3;
        final ArrayList arrayList = new ArrayList();
        if (dldVar.sets.isEmpty()) {
            C1(i, arrayList, false, (int) (System.currentTimeMillis() / 1000), dldVar.hash2, runnable);
            return;
        }
        ut6 ut6Var = this;
        int i4 = i;
        xj6 xj6Var2 = new xj6();
        int i5 = 0;
        while (i5 < dldVar.sets.size()) {
            final uzc uzcVar = dldVar.sets.get(i5);
            jpd jpdVar = (jpd) ut6Var.M.f(uzcVar.id);
            if (jpdVar != null) {
                uzc uzcVar2 = jpdVar.set;
                if (uzcVar2.hash == uzcVar.hash) {
                    uzcVar2.archived = uzcVar.archived;
                    uzcVar2.installed = uzcVar.installed;
                    uzcVar2.official = uzcVar.official;
                    xj6Var2.k(uzcVar2.id, jpdVar);
                    arrayList.add(jpdVar);
                    if (xj6Var2.m() == dldVar.sets.size()) {
                        ut6Var.C1(i4, arrayList, false, (int) (System.currentTimeMillis() / 1000), dldVar.hash2, null);
                    }
                    xj6Var = xj6Var2;
                    dldVar2 = dldVar;
                    i3 = i5;
                    i5 = i3 + 1;
                    xj6Var2 = xj6Var;
                    dldVar = dldVar2;
                }
            }
            arrayList.add(null);
            lce lceVar = new lce();
            k5c k5cVar = new k5c();
            lceVar.stickerset = k5cVar;
            k5cVar.id = uzcVar.id;
            k5cVar.access_hash = uzcVar.access_hash;
            ConnectionsManager connectionsManager = ut6Var.getConnectionsManager();
            final int i6 = i4;
            final ut6 ut6Var2 = ut6Var;
            xj6Var = xj6Var2;
            dldVar2 = dldVar;
            i3 = i5;
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: zs6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    pm.h3(new ql3(ut6.this, tLObject, arrayList, i3, xj6Var, uzcVar, dldVar2, i6));
                }
            };
            ut6Var = ut6Var2;
            i4 = i6;
            connectionsManager.sendRequest(lceVar, requestDelegate);
            i5 = i3 + 1;
            xj6Var2 = xj6Var;
            dldVar = dldVar2;
        }
        runnable.run();
    }

    public final boolean v() {
        return (this.a0[0] && this.K[0].size() < 5 && this.j0[2].isEmpty()) ? false : true;
    }

    public final void v1(String str, boolean z, jpd jpdVar, boolean z2, int i) {
        pm.h3(new mr6(this, str, (byte) 5));
        Utilities.d.b(new dt6(this, z2, jpdVar, i, str, z));
    }

    public final void w0(long j) {
        x0(j, true);
    }

    public final void w1(final boolean z, final ArrayList arrayList, final ArrayList arrayList2, final boolean z2, final boolean z3, final int i, final long j) {
        pm.h3(new vq6(this, z, (byte) 1));
        Utilities.d.b(new Runnable() { // from class: us6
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
                ut6 ut6Var;
                boolean z5;
                boolean z6;
                long j4;
                int i3;
                ut6 ut6Var2 = ut6.this;
                boolean z7 = z3;
                ArrayList arrayList3 = arrayList;
                int i4 = i;
                long j5 = j;
                boolean z8 = z;
                if (z7) {
                    j3 = arrayList3 != null ? 0L : 0L;
                    z4 = z8;
                    ut6Var = ut6Var2;
                    pm.i3(new k71(ut6Var, arrayList3, j5, z4), (arrayList3 != null || z7) ? j3 : 1000L);
                    if (arrayList3 == null) {
                        return;
                    }
                } else {
                    j3 = 0;
                    if (arrayList3 == null) {
                    }
                    z4 = z8;
                    ut6Var = ut6Var2;
                }
                Object[] objArr = 0;
                boolean z9 = z2;
                if (arrayList3 == null) {
                    ut6 ut6Var3 = ut6Var;
                    pm.h3(new kr6(ut6Var3, z4, i4, objArr == true ? 1 : 0));
                    ut6Var3.L1(z4, null, null, i4, 0L, z9);
                    return;
                }
                ut6 ut6Var4 = ut6Var;
                try {
                    final ArrayList arrayList4 = new ArrayList();
                    final xj6 xj6Var = new xj6();
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        vzc vzcVar = (vzc) arrayList3.get(i5);
                        arrayList4.add(vzcVar);
                        xj6Var.k(vzcVar.set.id, vzcVar);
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
                        ut6Var4.L1(z5, arrayList4, arrayList5, i3, j4, z6);
                        ut6Var4 = ut6Var4;
                    }
                    final int i6 = i3;
                    final boolean z10 = z6;
                    final long j6 = j4;
                    final boolean z11 = z5;
                    final ut6 ut6Var5 = ut6Var4;
                    pm.h3(new Runnable() { // from class: jr6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ut6 ut6Var6 = ut6.this;
                            ArrayList[] arrayListArr = ut6Var6.y0;
                            boolean z12 = z11;
                            arrayListArr[z12 ? 1 : 0] = arrayList5;
                            ut6Var6.x0[z12 ? 1 : 0] = xj6Var;
                            ut6Var6.w0[z12 ? 1 : 0] = arrayList4;
                            ut6Var6.t0[z12 ? 1 : 0] = j6;
                            ut6Var6.u0[z12 ? 1 : 0] = i6;
                            ut6Var6.v0 = z10;
                            ut6Var6.d1(z12 ? 6 : 3, true, false);
                            ut6Var6.getNotificationCenter().k(z12 ? jq7.C0 : jq7.B0, new Object[0]);
                        }
                    });
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
        });
    }

    public final void x(boolean z) {
        byte b = 1;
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
            jpd r0 = r0(str);
            if (r0 == null) {
                r0 = p0(str);
            }
            if (r0 == null) {
                e0(this.currentAccount).f1(str, false, true);
            }
        }
        if (!this.r0 && System.currentTimeMillis() - getUserConfig().l0 >= 86400000) {
            this.r0 = true;
            lce lceVar = new lce();
            lceVar.stickerset = new i5c();
            getConnectionsManager().sendRequest(lceVar, new qq6(this, b));
        }
        getMessagesController().G0();
    }

    public final void x0(long j, boolean z) {
        z1d z1dVar;
        if (getUserConfig().Z) {
            yhf userConfig = getUserConfig();
            int i = z ? userConfig.J : userConfig.I;
            int max = i != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - i) : 60;
            ArrayList arrayList = z ? this.o1 : this.n1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    z1dVar = null;
                    break;
                }
                z1dVar = (z1d) arrayList.get(i3);
                if (z1dVar.peer.user_id == j) {
                    break;
                } else {
                    i3++;
                }
            }
            if (z1dVar == null) {
                z1dVar = new z1d();
                umc umcVar = new umc();
                z1dVar.peer = umcVar;
                umcVar.user_id = j;
                arrayList.add(z1dVar);
            }
            z1dVar.rating = Math.exp(max / getMessagesController().X2) + z1dVar.rating;
            Collections.sort(arrayList, new ia6((byte) 10));
            if (arrayList.size() > 20) {
                vd4.w(1, arrayList);
            }
            getMessagesStorage().a.b(new ms6(this, j, z ? 3 : 1, z1dVar.rating));
            getNotificationCenter().k(z ? jq7.W0 : jq7.V0, new Object[0]);
        }
    }

    public final void x1(final und undVar, final long j, int i, int i3, final int i4, final int i5, long j3, final int i6, final int i7, final boolean z, final int i8) {
        long j4;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ArrayList<a9c> arrayList;
        if (i21.a) {
            ArrayList<a9c> arrayList2 = undVar.messages;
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
            sr2.v(sb, i9, " max_id=", i10, " min_id=");
            i11 = i5;
            sr2.v(sb, i4, " type = ", i11, " cache = ");
            i12 = i7;
            sr2.v(sb, i6, " classGuid = ", i12, " topReached=");
            z2 = z;
            sb.append(z2);
            xc4.b(sb.toString());
        } else {
            j4 = j;
            i9 = i;
            i10 = i3;
            i11 = i5;
            i12 = i7;
            z2 = z;
        }
        if (i6 != 0 && (arrayList = undVar.messages) != null && (((arrayList.isEmpty() && i4 == 0) || (undVar.messages.size() <= 1 && i4 != 0)) && !pth.B(j4))) {
            if (i6 == 2) {
                return;
            }
            R0(j, i9, i10, i4, i11, j3, 0, i12, i8, null, null);
        } else {
            if (i6 == 0) {
                uo5.T(undVar.messages);
                getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                getMessagesStorage().a.b(new gs6(this, i4, undVar.messages, z2, j, i3, i5, j3));
            }
            Utilities.g.b(new Runnable() { // from class: mt6
                @Override // java.lang.Runnable
                public final void run() {
                    und undVar2;
                    ut6 ut6Var;
                    xj6 xj6Var = new xj6();
                    int i13 = 0;
                    while (true) {
                        undVar2 = undVar;
                        if (i13 >= undVar2.users.size()) {
                            break;
                        }
                        w8d w8dVar = undVar2.users.get(i13);
                        xj6Var.k(w8dVar.id, w8dVar);
                        i13++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        int size2 = undVar2.messages.size();
                        ut6Var = ut6.this;
                        if (i14 >= size2) {
                            break;
                        }
                        n57 n57Var = new n57(ut6Var.currentAccount, undVar2.messages.get(i14), xj6Var, (xj6) null, true, false);
                        n57Var.R();
                        arrayList3.add(n57Var);
                        i14++;
                    }
                    ut6Var.getFileLoader().m(arrayList3);
                    boolean z3 = i6;
                    long j5 = j;
                    cs6 cs6Var = new cs6(ut6Var, undVar2, z3 ? 1 : 0, j5, arrayList3, i7, i5, z, i4, i8, (byte) 0);
                    if (ut6Var.getMessagesController().o4.z(j5)) {
                        ut6Var.getMessagesStorage().a.b(new yh6(ut6Var, arrayList3, cs6Var, (byte) 9));
                    } else {
                        cs6Var.run();
                    }
                }
            });
        }
    }

    public final void y() {
        if (getUserConfig().i0 != null) {
            String str = getUserConfig().i0;
            jpd r0 = r0(str);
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
        lce lceVar = new lce();
        lceVar.stickerset = new h5c();
        getConnectionsManager().sendRequest(lceVar, new qq6(this, (byte) 7));
    }

    public final void y0(long j) {
        w8d b22;
        if (!getUserConfig().Z || !pth.D(j) || (b22 = getMessagesController().b2(Long.valueOf(j))) == null || b22.bot || b22.self) {
            return;
        }
        getMessagesStorage().a.b(new ur6(this, j, (byte) 3));
    }

    public final void y1(mfb mfbVar, long j, int i, boolean z) {
        boolean z2;
        if (mfbVar != null && i != 0) {
            this.b = mfbVar;
            this.a = j;
        }
        SharedPreferences.Editor edit = getMessagesController().d4.edit();
        this.e = i;
        edit.putInt("menuBotsUpdateDate", i).commit();
        this.d = true;
        byte b = 0;
        if (mfbVar != null) {
            if (!z) {
                getMessagesStorage().s1(mfbVar.users, null, true, true);
            }
            getMessagesController().o4(mfbVar.users, z);
            pm.h3(new kt6(this, b));
            z2 = false;
            for (int i3 = 0; i3 < mfbVar.bots.size(); i3++) {
                if (mfbVar.bots.get(i3) instanceof TLRPC.TL_attachMenuBot_layer162) {
                    mfbVar.bots.get(i3).show_in_attach_menu = true;
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (!z) {
            getMessagesStorage().a.b(new o87((Object) this, (Object) mfbVar, j, i, (byte) 8));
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

    public final void z1(kkd kkdVar, int i, boolean z) {
        if (kkdVar != null) {
            this.H = kkdVar;
            this.J = i;
            getMessagesController().o4(kkdVar.users, z);
            pm.h3(new kt6(this, (byte) 2));
        }
        if (!z) {
            if (kkdVar != null) {
                getMessagesStorage().a.b(new x65((Object) this, (Object) kkdVar, i, (byte) 9));
            }
            this.I = false;
        } else if (kkdVar == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
            V0(false);
        } else {
            this.I = false;
        }
    }
}
